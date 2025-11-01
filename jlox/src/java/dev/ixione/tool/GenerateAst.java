package dev.ixione.tool;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;

public final class GenerateAst {

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.out.println("Usage: generate_ast <output directory>");
            System.exit(64);
        }

        var outputDir = args[0];
        defineAst(
                outputDir, "Expr", Arrays.asList(
                        "Binary   : Expr left, Token operator, Expr right",
                        "Grouping : Expr expression",
                        "Literal  : Object value",
                        "Unary    : Token operator, Expr right"
                )
        );
    }

    public static void defineAst(String outputDir, String baseName, List<String> types)
            throws IOException {
        var path = outputDir + "/" + baseName + ".java";
        var writer = new PrintWriter(path, Charset.defaultCharset());

        writer.println("package dev.ixione.lox;");
        writer.println();
        writer.println("import java.util.List;");
        writer.println();
        writer.println("public sealed interface " + baseName + " {");

        // The AST classes
        for (var type : types) {
            var parts = type.split(":");
            var className = parts[0].trim();
            var fields = parts[1].trim();
            defineType(writer, baseName, className, fields);
            writer.println();
        }

        writer.println("}");
        writer.close();
    }

    public static void defineType(PrintWriter writer, String baseName, String className, String fieldList) {
        writer.println("    public record " + className + "(" + fieldList + ") implements " + baseName + " {}");
    }

}
