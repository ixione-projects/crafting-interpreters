package dev.ixione.lox;

import java.util.List;

public sealed interface Expr {
    public record Binary(Expr left, Token operator, Expr right) implements Expr {
    }

    public record Grouping(Expr expression) implements Expr {
    }

    public record Literal(Object value) implements Expr {
    }

    public record Unary(Token operator, Expr right) implements Expr {
    }

}
