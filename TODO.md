1. update buildSrc project structure
2. create integration test sub project shared between jlox and klox

3. Add context to visiter pattern (environment, string buffer, ...)

4. Rename Scanner to Lexer
5. In Token remove literal and line
6. Add Lexer as argument to Parser
7. Add ErrorReporter interface as an argument to Parser
8. Peek and Match should be the main operations of the Parser

9. There is currently a bug where a method named 'constructor' will override the actual constructor
