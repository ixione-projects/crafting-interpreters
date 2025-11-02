package dev.ixione.lox;

import static dev.ixione.lox.TokenType.GREATER_EQUAL;
import static dev.ixione.lox.TokenType.LESS_EQUAL;

import java.util.Objects;

import dev.ixione.lox.Expr.Binary;
import dev.ixione.lox.Expr.Grouping;
import dev.ixione.lox.Expr.Literal;
import dev.ixione.lox.Expr.Unary;

public final class Interpreter implements Expr.Visitor<Object> {

    public static class InterpretError extends RuntimeException {
        public InterpretError(String message) {
            super(message);
        }
    }

    public void interpret(Expr expression) {
        try {
            System.out.println(stringify(evaluate(expression)));
        } catch (RuntimeError error) {
            Lox.runtimeError(error);
        } catch (InterpretError error) {
            error.printStackTrace(System.out);
            System.exit(70);
        }
    }

    public Object evaluate(Expr expr) {
        return expr.accept(this);
    }

    @Override
    public Object visitBinaryExpr(Binary expr) {
        var left = evaluate(expr.left());
        var right = evaluate(expr.right());

        return switch (expr.operator().type()) {
            case BANG_EQUAL -> !isEqual(left, right);
            case EQUAL_EQUAL -> isEqual(left, right);
            case GREATER -> {
                checkNumberOperands(expr.operator(), left, right);
                yield (double) left > (double) right;
            }
            case GREATER_EQUAL -> {
                checkNumberOperands(expr.operator(), left, right);
                yield (double) left >= (double) right;
            }
            case LESS -> {
                checkNumberOperands(expr.operator(), left, right);
                yield (double) left < (double) right;
            }
            case LESS_EQUAL -> {
                checkNumberOperands(expr.operator(), left, right);
                yield (double) left <= (double) right;
            }
            case MINUS -> {
                checkNumberOperands(expr.operator(), left, right);
                yield (double) left - (double) right;
            }
            case PLUS -> {
                if (left instanceof Double dLeft && right instanceof Double dRight) {
                    yield dLeft + dRight;
                }

                if (left instanceof String sLeft && right instanceof String sRight) {
                    yield sLeft + sRight;
                }

                throw new RuntimeError(expr.operator(), "Operands must be two numbers or two strings");
            }
            case SLASH -> {
                checkNumberOperands(expr.operator(), left, right);
                yield (double) left / (double) right;
            }
            case STAR -> {
                checkNumberOperands(expr.operator(), left, right);
                yield (double) left * (double) right;
            }
            default -> throw new InterpretError("unreachable");
        };
    }

    @Override
    public Object visitGroupingExpr(Grouping expr) {
        return evaluate(expr.expression());
    }

    @Override
    public Object visitLiteralExpr(Literal expr) {
        return expr.value();
    }

    @Override
    public Object visitUnaryExpr(Unary expr) {
        var right = evaluate(expr.right());

        return switch (expr.operator().type()) {
            case MINUS -> {
                checkNumberOperand(expr.operator(), right);
                yield -((double) right);
            }
            case BANG -> !isTruthy(right);
            default -> throw new InterpretError("unreachable");
        };
    }

    public void checkNumberOperand(Token operator, Object operand) {
        if (!(operand instanceof Double)) {
            throw new RuntimeError(operator, "Operand must be a number");
        }
    }

    public void checkNumberOperands(Token operator, Object left, Object right) {
        if (!(left instanceof Double) || !(right instanceof Double)) {
            throw new RuntimeError(operator, "Operands must be a numbers");
        }
    }

    public boolean isTruthy(Object object) {
        if (object == null) {
            return false;
        }

        if (object instanceof Boolean) {
            return (boolean) object;
        }

        return true;
    }

    public boolean isEqual(Object a, Object b) {
        return Objects.equals(a, b);
    }

    public String stringify(Object object) {
        if (object == null) {
            return "nil";
        }

        if (object instanceof Double) {
            String text = object.toString();
            if (text.endsWith(".0")) {
                text = text.substring(0, text.length() - 2);
            }
            return text;
        }

        return object.toString();
    }

}
