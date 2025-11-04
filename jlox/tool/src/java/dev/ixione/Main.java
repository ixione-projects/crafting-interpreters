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
                        "Assign   : Token name, Expr value",
                        "Binary   : Expr left, Token operator, Expr right",
                        "Call     : Expr callee, Token paren, List<Expr> arguments",
                        "Grouping : Expr expression",
                        "Literal  : Object value",
                        "Logical  : Expr left, Token operator, Expr right",
                        "Unary    : Token operator, Expr right",
                        "Variable : Token name"
                )
        );

        GenerateAst.defineAst(
                outputDir, "Stmt", Arrays.asList(
                        "Block      : List<Stmt> statements",
                        "Expression : Expr expression",
                        "Function   : Token name, List<Token> params, List<Stmt> body",
                        "If         : Expr condition, Stmt thenBranch, Stmt elseBranch",
                        "Return     : Token keyword, Expr value",
                        "Var        : Token name, Expr initializer",
                        "While      : Expr condition, Stmt body"
                )
        );
    }

}
