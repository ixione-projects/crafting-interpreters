package dev.ixione

import dev.ixione.lox.Lox
import kotlin.system.exitProcess

fun main(args: Array<String>) {
    if (args.size > 1) {
        println("Usage: jlox [script]");
        exitProcess(64);
    }

    if (args.size == 1) {
        Lox.runFile(args[0])
    } else {
        Lox.runPrompt()
    }
}
