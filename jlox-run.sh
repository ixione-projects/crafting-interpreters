#!/usr/bin/env bash

gradle clean :jlox:lox:run --args="$HOME/src/crafting-interpreters/script.lox"
