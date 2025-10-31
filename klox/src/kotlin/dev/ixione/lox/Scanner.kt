package dev.ixione.lox

class Scanner(
    val source: String,
    val tokens: MutableList<Token> = mutableListOf(),
    var start: Int = 0,
    var current: Int = 0,
    var line: Int = 1
) {
    companion object {
        val keywords: Map<String, TokenType> = mapOf(
            "and" to TokenType.AND,
            "class" to TokenType.CLASS,
            "else" to TokenType.ELSE,
            "false" to TokenType.FALSE,
            "for" to TokenType.FOR,
            "fun" to TokenType.FUN,
            "if" to TokenType.IF,
            "nil" to TokenType.NIL,
            "or" to TokenType.OR,
            "print" to TokenType.PRINT,
            "return" to TokenType.RETURN,
            "super" to TokenType.SUPER,
            "this" to TokenType.THIS,
            "true" to TokenType.TRUE,
            "var" to TokenType.VAR,
            "while" to TokenType.WHILE,
        )
    }

    fun scanTokens(): List<Token> {
        while (!isAtEnd()) {
            // We are at the beginning of the next lexeme.
            start = current
            scanToken()
        }

        tokens.add(Token(line = line))
        return tokens
    }

    fun scanToken() {
        var c = advance();
        when (c) {
            '(' -> addToken(TokenType.LEFT_PAREN)
            ')' -> addToken(TokenType.RIGHT_PAREN)
            '{' -> addToken(TokenType.LEFT_BRACE)
            '}' -> addToken(TokenType.RIGHT_BRACE)
            ',' -> addToken(TokenType.COMMA)
            '.' -> addToken(TokenType.DOT)
            '-' -> addToken(TokenType.MINUS)
            '+' -> addToken(TokenType.PLUS)
            ';' -> addToken(TokenType.SEMICOLON)
            '*' -> addToken(TokenType.STAR)
            '!' -> addToken(if (match('=')) TokenType.BANG_EQUAL else TokenType.BANG)
            '=' -> addToken(if (match('=')) TokenType.EQUAL_EQUAL else TokenType.EQUAL)
            '<' -> addToken(if (match('=')) TokenType.LESS_EQUAL else TokenType.LESS)
            '>' -> addToken(if (match('=')) TokenType.GREATER_EQUAL else TokenType.GREATER)
            '/' -> {
                if (match('/')) {
                    // A comment goes until the end of the line
                    var peek = peek();
                    while (peek != '\n' && peek != '\u0000') {
                        advance();
                        peek = peek();
                    }
                } else {
                    addToken(TokenType.SLASH);
                }
            }

            ' ', '\r', '\t' -> {
                /* ignore whitespace */
            }

            '\n' -> ++line;
            '"' -> string();
            else -> {
                if (isDigit(c)) {
                    number();
                } else if (isAlpha(c)) {
                    identifier();
                } else {
                    Lox.error(line, "Unexpected character.");
                }
            }
        }
    }

    fun identifier() {
        while (isAlphaNumeric(peek())) {
            advance();
        }

        addToken(keywords[source.substring(start, current)] ?: TokenType.IDENTIFIER)
    }

    fun number() {
        while (isDigit(peek())) {
            advance();
        }

        // Look for a fractional part
        if (peek() == '.' && isDigit(peekNext())) {
            // Consume the "."
            advance();

            while (isDigit(peek())) {
                advance();
            }
        }

        addToken(TokenType.NUMBER, source.substring(start, current).toDouble());
    }

    fun string() {
        var peek = peek();
        while (peek != '"' && peek != '\u0000') {
            if (peek == '\n') {
                ++line;
            }
            advance();
            peek = peek();
        }

        if (peek == '\u0000') {
            Lox.error(line, "Unterminated string.");
            return;
        }

        // The closing "
        advance();

        // Trim the surrounding quotes.
        addToken(TokenType.STRING, source.substring(start + 1, current - 1));
    }

    fun match(expected: Char): Boolean {
        if (peek() == expected) {
            ++current;
            return true;
        }

        return false;
    }

    fun peek(): Char {
        if (isAtEnd()) {
            return '\u0000';
        }
        return source[current];
    }

    fun peekNext(): Char {
        if (current + 1 >= source.length) {
            return '\u0000';
        }
        return source[current + 1];
    }

    fun isAlpha(c: Char) = c in 'a'..'z' || c in 'A'..'Z' || c == '_'

    fun isDigit(c: Char) = c in '0'..'9'

    fun isAlphaNumeric(c: Char) = isAlpha(c) || isDigit(c)

    fun isAtEnd() = current >= source.length

    fun advance() = source[current++]

    fun addToken(type: TokenType) {
        addToken(type, null)
    }

    fun addToken(type: TokenType, literal: Any?) {
        var lexeme = source.substring(start, current)
        tokens.add(Token(type, lexeme, literal, line))
    }

}
