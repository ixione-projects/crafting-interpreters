package dev.ixione.lox;

public record Token(TokenType type, String lexeme, Object literal, int line) {
    public Token(TokenType type, Token token) {
        this(type, token.lexeme, token.literal, token.line);
    }
}
