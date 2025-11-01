package dev.ixione;

import java.io.IOException;
import java.util.Arrays;

import dev.ixione.tool.GenerateAst;

public interface Main {

    static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.out.println("Usage: generate_ast <output directory>");
            System.exit(64);
        }

        var outputDir = args[0];
        GenerateAst.defineAst(
                outputDir, "Expr", Arrays.asList(
                        "Binary   : Expr left, Token operator, Expr right",
                        "Grouping : Expr expression",
                        "Literal  : Object value",
                        "Unary    : Token operator, Expr right"
                )
        );
    }

}
