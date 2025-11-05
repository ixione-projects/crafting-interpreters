package dev.ixione.lox;

import static dev.ixione.lox.TokenType.CONSTRUCTOR;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dev.ixione.lox.Expr.Assign;
import dev.ixione.lox.Expr.Binary;
import dev.ixione.lox.Expr.Call;
import dev.ixione.lox.Expr.Get;
import dev.ixione.lox.Expr.Grouping;
import dev.ixione.lox.Expr.Literal;
import dev.ixione.lox.Expr.Logical;
import dev.ixione.lox.Expr.Set;
import dev.ixione.lox.Expr.This;
import dev.ixione.lox.Expr.Unary;
import dev.ixione.lox.Expr.Variable;
import dev.ixione.lox.Stmt.Block;
import dev.ixione.lox.Stmt.Class;
import dev.ixione.lox.Stmt.Expression;
import dev.ixione.lox.Stmt.Function;
import dev.ixione.lox.Stmt.If;
import dev.ixione.lox.Stmt.Return;
import dev.ixione.lox.Stmt.Var;
import dev.ixione.lox.Stmt.While;

public final class Resolver implements Expr.Visitor<Void>, Stmt.Visitor<Void> {
    public enum FunctionType {
        NONE, FUNCTION, METHOD, CONSTRUCTOR,
    }

    public enum ClassType {
        NONE, CLASS
    }

    public final Interpreter interpreter;
    public final Deque<Map<String, Boolean>> scopes = new ArrayDeque<>();
    public FunctionType currentFunction = FunctionType.NONE;
    public ClassType currentClass = ClassType.NONE;

    public Resolver(Interpreter interpreter) {
        this.interpreter = interpreter;
    }

    public void resolve(List<Stmt> statements) {
        for (Stmt statement : statements) {
            resolve(statement);
        }
    }

    @Override
    public Void visitBlockStmt(Block stmt) {
        beginScope();
        resolve(stmt.statements());
        endScope();
        return null;
    }

    @Override
    public Void visitClassStmt(Class stmt) {
        var enclosingClass = currentClass;
        currentClass = ClassType.CLASS;

        declare(stmt.name());
        define(stmt.name());

        beginScope();
        scopes.peek().put("this", true);

        for (Stmt.Function method : stmt.methods()) {
            var declaration = FunctionType.METHOD;
            if (method.name().type() == CONSTRUCTOR) {
                declaration = FunctionType.CONSTRUCTOR;
            }
            resolveFunction(method, declaration);
        }

        endScope();
        currentClass = enclosingClass;
        return null;
    }

    @Override
    public Void visitExpressionStmt(Expression stmt) {
        resolve(stmt.expression());
        return null;
    }

    @Override
    public Void visitFunctionStmt(Function stmt) {
        declare(stmt.name());
        define(stmt.name());
        resolveFunction(stmt, FunctionType.FUNCTION);
        return null;
    }

    @Override
    public Void visitIfStmt(If stmt) {
        resolve(stmt.condition());
        resolve(stmt.thenBranch());
        if (stmt.elseBranch() != null) {
            resolve(stmt.elseBranch());
        }
        return null;
    }

    @Override
    public Void visitReturnStmt(Return stmt) {
        if (currentFunction == FunctionType.NONE) {
            Lox.error(stmt.keyword(), "Can't return from top level code");
        }

        if (stmt.value() != null) {
            if (currentFunction == FunctionType.CONSTRUCTOR) {
                Lox.error(stmt.keyword(), "Can't return a value from a constructor");
            }
            resolve(stmt.value());
        }
        return null;
    }

    @Override
    public Void visitVarStmt(Var stmt) {
        declare(stmt.name());
        if (stmt.initializer() != null) {
            resolve(stmt.initializer());
        }
        define(stmt.name());
        return null;
    }

    @Override
    public Void visitWhileStmt(While stmt) {
        resolve(stmt.condition());
        resolve(stmt.body());
        return null;
    }

    @Override
    public Void visitAssignExpr(Assign expr) {
        resolve(expr.value());
        resolveLocal(expr, expr.name());
        return null;
    }

    @Override
    public Void visitBinaryExpr(Binary expr) {
        resolve(expr.left());
        resolve(expr.right());
        return null;
    }

    @Override
    public Void visitCallExpr(Call expr) {
        resolve(expr.callee());
        for (var argument : expr.arguments()) {
            resolve(argument);
        }
        return null;
    }

    @Override
    public Void visitGetExpr(Get expr) {
        resolve(expr.object());
        return null;
    }

    @Override
    public Void visitGroupingExpr(Grouping expr) {
        resolve(expr.expression());
        return null;
    }

    @Override
    public Void visitLiteralExpr(Literal expr) {
        return null;
    }

    @Override
    public Void visitLogicalExpr(Logical expr) {
        resolve(expr.left());
        resolve(expr.right());
        return null;
    }

    @Override
    public Void visitSetExpr(Set expr) {
        resolve(expr.value());
        resolve(expr.object());
        return null;
    }

    @Override
    public Void visitThisExpr(This expr) {
        if (currentClass == ClassType.NONE) {
            Lox.error(expr.keyword(), "Can't use 'this' outside of a class");
            return null;
        }

        resolveLocal(expr, expr.keyword());
        return null;
    }

    @Override
    public Void visitUnaryExpr(Unary expr) {
        resolve(expr.right());
        return null;
    }

    @Override
    public Void visitVariableExpr(Variable expr) {
        if (!scopes.isEmpty() && scopes.peek().get(expr.name().lexeme()) == Boolean.FALSE) {
            Lox.error(expr.name(), "Can't read local variable in its own initializer");
        }
        resolveLocal(expr, expr.name());
        return null;
    }

    public void resolve(Stmt stmt) {
        stmt.accept(this);
    }

    public void resolve(Expr expr) {
        expr.accept(this);
    }

    public void resolveFunction(Stmt.Function function, FunctionType type) {
        var enclosingFunction = currentFunction;
        currentFunction = type;

        beginScope();
        for (var param : function.params()) {
            declare(param);
            define(param);
        }
        resolve(function.body());
        endScope();

        currentFunction = enclosingFunction;
    }

    public void beginScope() {
        scopes.push(new HashMap<>());
    }

    public void endScope() {
        scopes.pop();
    }

    public void declare(Token name) {
        if (scopes.isEmpty()) {
            return;
        }
        var scope = scopes.peek();
        if (scope.containsKey(name.lexeme())) {
            Lox.error(name, "Already a variable with this name in this scope");
        }
        scope.put(name.lexeme(), false);
    }

    public void define(Token name) {
        if (scopes.isEmpty()) {
            return;
        }
        scopes.peek().put(name.lexeme(), true);
    }

    public void resolveLocal(Expr expr, Token name) {
        var i = scopes.size() - 1;
        for (var scope : scopes) {
            if (scope.containsKey(name.lexeme())) {
                interpreter.resolve(expr, scopes.size() - 1 - i);
                return;
            }
            i -= 1;
        }
    }
}
