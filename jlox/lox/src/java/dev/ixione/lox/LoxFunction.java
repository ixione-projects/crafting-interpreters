package dev.ixione.lox;

import java.util.List;

public final class LoxFunction implements LoxCallable {
    public final Stmt.Function declaration;
    public final Environment closure;
    public final boolean isConstructor;

    public LoxFunction(Stmt.Function declaration, Environment closure, boolean isConstructor) {
        this.declaration = declaration;
        this.closure = closure;
        this.isConstructor = isConstructor;
    }

    public LoxFunction bind(LoxInstance instance) {
        var environment = new Environment(closure);
        environment.define("this", instance);
        return new LoxFunction(declaration, environment, isConstructor);
    }

    @Override
    public int arity() {
        return declaration.params().size();
    }

    @Override
    public Object call(Interpreter interpreter, List<Object> arguments) {
        var environment = new Environment(closure);
        for (int i = 0; i < declaration.params().size(); ++i) {
            environment.define(declaration.params().get(i).lexeme(), arguments.get(i));
        }

        try {
            interpreter.executeBlock(declaration.body(), environment);
        } catch (Return returnValue) {
            if (isConstructor) {
                return closure.getAt(0, "this");
            }
            return returnValue.value;
        }

        if (isConstructor) {
            return closure.getAt(0, "this");
        }
        return null;
    }

    @Override
    public String toString() {
        if (isConstructor) {
            return "<init " + declaration.name().lexeme() + ">";
        }
        return "<fn " + declaration.name().lexeme() + ">";
    }
}
