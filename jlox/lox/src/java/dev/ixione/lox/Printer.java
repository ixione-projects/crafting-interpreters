package dev.ixione.lox;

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

public final class Printer implements Expr.Visitor<String> {

    public String print(Expr expr) {
        return expr.accept(this);
    }

    @Override
    public String visitAssignExpr(Assign expr) {
        throw new UnsupportedOperationException("Unimplemented method 'visitAssignExpr'");
    }

    @Override
    public String visitBinaryExpr(Binary expr) {
        throw new UnsupportedOperationException("Unimplemented method 'visitBinaryExpr'");
    }

    @Override
    public String visitCallExpr(Call expr) {
        throw new UnsupportedOperationException("Unimplemented method 'visitCallExpr'");
    }

    @Override
    public String visitGetExpr(Get expr) {
        throw new UnsupportedOperationException("Unimplemented method 'visitGetExpr'");
    }

    @Override
    public String visitGroupingExpr(Grouping expr) {
        throw new UnsupportedOperationException("Unimplemented method 'visitGroupingExpr'");
    }

    @Override
    public String visitLiteralExpr(Literal expr) {
        throw new UnsupportedOperationException("Unimplemented method 'visitLiteralExpr'");
    }

    @Override
    public String visitLogicalExpr(Logical expr) {
        throw new UnsupportedOperationException("Unimplemented method 'visitLogicalExpr'");
    }

    @Override
    public String visitSetExpr(Set expr) {
        throw new UnsupportedOperationException("Unimplemented method 'visitSetExpr'");
    }

    @Override
    public String visitThisExpr(This expr) {
        throw new UnsupportedOperationException("Unimplemented method 'visitThisExpr'");
    }

    @Override
    public String visitUnaryExpr(Unary expr) {
        throw new UnsupportedOperationException("Unimplemented method 'visitUnaryExpr'");
    }

    @Override
    public String visitVariableExpr(Variable expr) {
        throw new UnsupportedOperationException("Unimplemented method 'visitVariableExpr'");
    }

}
