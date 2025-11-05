package dev.ixione.lox;

import java.util.List;

public sealed interface LoxCallable permits LoxBuiltin, LoxFunction, LoxClass {
    int arity();

    Object call(Interpreter interpreter, List<Object> arguments);
}
