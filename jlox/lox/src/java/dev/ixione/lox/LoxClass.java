package dev.ixione.lox;

import java.util.List;
import java.util.Map;

public final class LoxClass implements LoxCallable {
    public final String name;
    public final Map<String, LoxFunction> methods;

    public LoxClass(String name, Map<String, LoxFunction> methods) {
        this.name = name;
        this.methods = methods;
    }

    public LoxFunction findMethod(String name) {
        if (methods.containsKey(name)) {
            return methods.get(name);
        }
        return null;
    }

    @Override
    public int arity() {
        var constructor = findMethod("constructor");
        if (constructor == null) {
            return 0;
        }
        return constructor.arity();
    }

    @Override
    public Object call(Interpreter interpreter, List<Object> arguments) {
        var instance = new LoxInstance(this);
        var constructor = findMethod("constructor");
        if (constructor != null) {
            constructor.bind(instance).call(interpreter, arguments);
        }
        return instance;
    }

    @Override
    public String toString() {
        return name;
    }
}
