package dev.ixione.tools;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.List;

public final class GenerateAst {

    public static void defineAst(String outputDir, String baseName, List<String> types)
            throws IOException {
        var path = outputDir + "/" + baseName + ".java";
        var writer = new PrintWriter(path, Charset.defaultCharset());

        writer.println("package dev.ixione.lox;");
        writer.println();
        writer.println("import java.util.List;");
        writer.println();
        writer.println("public sealed interface " + baseName + " {");
        writer.println();

        defineVisitor(writer, baseName, types);

        // The base accept() method
        writer.println();
        writer.println("    public abstract <R> R accept(Visitor<R> visitor);");
        writer.println();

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
        writer.println("    public record " + className + "(" + fieldList + ") implements " + baseName + " {");

        // Visitor pattern
        writer.println("        @Override");
        writer.println("        public <R> R accept(Visitor<R> visitor) {");
        writer.println("            return visitor.visit" + className + baseName + "(this);");
        writer.println("        }");

        writer.println("    }");
    }

    public static void defineVisitor(PrintWriter writer, String baseName, List<String> types) {
        writer.println("    public interface Visitor<R> {");

        for (var type : types) {
            var typeName = type.split(":")[0].trim();
            writer.println(
                    "        R visit" + typeName + baseName + "(" + typeName + " " + baseName.toLowerCase() + ");"
            );
            writer.println();
        }

        writer.println("    }");
    }

}
