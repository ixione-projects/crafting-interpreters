package dev.ixione.lox;

import java.util.List;

public sealed interface LoxBuiltin extends LoxCallable {
    public static final class Print implements LoxBuiltin {
        @Override
        public int arity() {
            return 1;
        }

        @Override
        public Object call(Interpreter interpreter, List<Object> arguments) {
            System.out.println(stringify(arguments.get(0)));
            return null;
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

        @Override
        public String toString() {
            return "<native fn>";
        }
    }

    public static final class Clock implements LoxBuiltin {
        @Override
        public int arity() {
            return 0;
        }

        @Override
        public Object call(Interpreter interpreter, List<Object> arguments) {
            return System.currentTimeMillis() / 1000.0;
        }

        @Override
        public String toString() {
            return "<native fn>";
        }
    }
}
