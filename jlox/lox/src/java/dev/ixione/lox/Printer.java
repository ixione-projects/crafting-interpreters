package dev.ixione.lox;

import dev.ixione.lox.Expr.Assign;
import dev.ixione.lox.Expr.Binary;
import dev.ixione.lox.Expr.Call;
import dev.ixione.lox.Expr.Grouping;
import dev.ixione.lox.Expr.Literal;
import dev.ixione.lox.Expr.Logical;
import dev.ixione.lox.Expr.Unary;
import dev.ixione.lox.Expr.Variable;

public final class Printer implements Expr.Visitor<String> {

    public String print(Expr expr) {
        return expr.accept(this);
    }

    @Override
    public String visitAssignExpr(Assign expr) {
        return parenthesize(expr.name().lexeme(), expr.value());
    }

    @Override
    public String visitBinaryExpr(Binary expr) {
        return parenthesize(expr.operator().lexeme(), expr.left(), expr.right());
    }

    @Override
    public String visitCallExpr(Call expr) {
        Expr[] exprs = new Expr[expr.arguments().size() + 1];
        exprs[0] = expr.callee();
        for (int i = 0; i < expr.arguments().size(); ++i) {
            exprs[i + 1] = expr.arguments().get(i);
        }
        return parenthesize("call", exprs);
    }

    @Override
    public String visitGroupingExpr(Grouping expr) {
        return parenthesize("group", expr.expression());
    }

    @Override
    public String visitLiteralExpr(Literal expr) {
        if (expr.value() == null) {
            return "nil";
        }
        return expr.value().toString();
    }

    @Override
    public String visitLogicalExpr(Logical expr) {
        return parenthesize(expr.operator().lexeme(), expr.left(), expr.right());
    }

    @Override
    public String visitUnaryExpr(Unary expr) {
        return parenthesize(expr.operator().lexeme(), expr.right());
    }

    @Override
    public String visitVariableExpr(Variable expr) {
        return expr.name().lexeme();
    }

    public String parenthesize(String name, Expr... exprs) {
        StringBuilder builder = new StringBuilder();

        builder.append("(").append(name);
        for (Expr expr : exprs) {
            builder.append(" ");
            builder.append(expr.accept(this));
        }
        builder.append(")");

        return builder.toString();
    }

}
