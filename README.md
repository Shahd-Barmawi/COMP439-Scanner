# COMP439 - Lexical Analyzer

## Assignment 1 - Scanner

A lexical analyzer implemented in Java for the
Programming Languages and Translators course.

## Features

- Character-by-character source file reading.
- Reserved word recognition.
- Standard identifier recognition.
- User-defined name recognition.
- Integer and floating-point number recognition.
- Single-character and multi-character symbols.
- Case-insensitive token recognition.
- Comment and whitespace handling.
- Lexical error detection (E1-E5).
- Error recovery and continued scanning.
- Incremental token retrieval using getToken().

## Project Structure

- src/Main.java
- src/Token.java
- src/TokenTable.java
- src/LexicalAnalyzer.java
- tests/

## Compilation

```powershell
javac -d out src/*.java
```

## Execution

```powershell
java -cp out Main tests/full_test.txt
```

## Output

The scanner displays the following information:

- Token index
- Line number
- Lexeme
- Token ID
- Token type

Lexical errors are reported with their error code,
line number, and invalid symbol.

## Lexical Errors

| Code | Description |
|------|-------------|
| E1 | Unknown character |
| E2 | Consecutive underscores in a name |
| E3 | Trailing underscore in a name |
| E4 | Missing digits after a decimal point |
| E5 | Invalid operator pair |

## Testing

The project includes test files covering token recognition,
lexical errors, error recovery, comments, whitespace,
range operators, and end-of-file boundary conditions.