package dev.ixione.lox;

import static dev.ixione.lox.TokenType.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class ScannerTest {

    @Test
    void testScanTokens() {
        assertEquals("left", "right", "message");
        var input = "=+(){},;";

        record Test(TokenType type, String lexeme) {
        }

        var tests = new Test[] {
                new Test(EQUAL, "="),
                new Test(PLUS, "+"),
                new Test(LEFT_PAREN, "("),
                new Test(RIGHT_PAREN, ")"),
                new Test(LEFT_BRACE, "{"),
                new Test(RIGHT_BRACE, "}"),
                new Test(COMMA, ","),
                new Test(SEMICOLON, ";"),
                new Test(EOF, ""),
        };

        var actual = new Scanner(input).scanTokens();
        for (var i = 0; i < tests.length; ++i) {
            assertEquals(
                    tests[i].type, actual.get(i).type(),
                    "tests[%d] - wrong type: expected=%s, actual=%s".formatted(i, tests[i].type, actual.get(i).type())
            );
            assertEquals(
                    tests[i].lexeme, actual.get(i).lexeme(), "tests[%d] - wrong lexeme: expected=%s, actual=%s"
                            .formatted(i + 1, tests[i].lexeme, actual.get(i).lexeme())
            );
        }
    }

}
