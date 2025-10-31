package dev.ixione.lox;

import java.io.File
import java.nio.charset.Charset
import kotlin.system.exitProcess

object Lox {

    var hadError = false;

    fun runFile(path: String) {
        val bytes = File(path).readBytes()
        run(String(bytes, Charset.defaultCharset()))

        if (hadError) {
            exitProcess(65)
        }
    }

    fun runPrompt() {
        print("> ");
        var line = readlnOrNull()
        while (line != null) {
            run(line);
            hadError = false;

            print("> ");
            line = readlnOrNull()
        }
    }

    fun run(source: String) {
        val scanner = Scanner(source)
        scanner.scanTokens().forEach {
            println(it);
        }
    }

    fun error(line: Int, message: String) {
        report(line, "", message);
    }

    fun report(line: Int, where: String, message: String) {
        println("[line $line] Error$where: $message");
        hadError = true;
    }

}
