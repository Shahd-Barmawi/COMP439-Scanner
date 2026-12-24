import java.io.FileReader;
import java.io.IOException;

public class LexicalAnalyzer {

    private FileReader reader;

    private int currentChar;
    private int nextChar;

    private int line = 1;
    private int tokenIndex = 0;

    public LexicalAnalyzer(String fileName) throws IOException {

        reader = new FileReader(fileName);

        currentChar = reader.read();
        nextChar = reader.read();
    }

    private void readChar() throws IOException {

        if (currentChar == '\n') {
            line++;
        }

        currentChar = nextChar;
        nextChar = reader.read();
    }

    private boolean isLetter(int ch) {

        return (ch >= 'a' && ch <= 'z')
                || (ch >= 'A' && ch <= 'Z');
    }

    private boolean isDigit(int ch) {

        return ch >= '0' && ch <= '9';
    }

    private void reportError(String code, int errorLine,
                             String lexeme) {

        System.out.println(
            "Error " + code
            + " | Line: " + errorLine
            + " | Symbol: " + lexeme
        );
    }

    private Token scanName() throws IOException {

        StringBuilder lexeme = new StringBuilder();

        int startLine = line;

        boolean consecutiveUnderscores = false;

        while (isLetter(currentChar)
                || isDigit(currentChar)
                || currentChar == '_') {

            if (currentChar == '_' && nextChar == '_') {
                consecutiveUnderscores = true;
            }

            lexeme.append((char) currentChar);

            readChar();
        }

        String word = lexeme.toString();

        boolean invalid = false;

        if (consecutiveUnderscores) {

            reportError("E2", startLine, word);

            invalid = true;
        }

        if (word.endsWith("_")) {

            reportError("E3", startLine, word);

            invalid = true;
        }

        if (invalid) {
            return null;
        }

        Integer id = TokenTable.getReservedWordId(word);

        if (id != null) {

            return new Token(
                ++tokenIndex,
                startLine,
                word,
                id,
                "reserved word"
            );
        }

        id = TokenTable.getStandardIdentifierId(word);

        if (id != null) {

            return new Token(
                ++tokenIndex,
                startLine,
                word,
                id,
                "standard identifier"
            );
        }

        return new Token(
            ++tokenIndex,
            startLine,
            word,
            40,
            "name"
        );
    }

    private Token scanNumber() throws IOException {

        StringBuilder lexeme = new StringBuilder();

        int startLine = line;

        while (isDigit(currentChar)) {

            lexeme.append((char) currentChar);

            readChar();
        }

        if (currentChar == '.' && nextChar != '.') {

            lexeme.append((char) currentChar);

            readChar();

            if (!isDigit(currentChar)) {

                reportError(
                    "E4",
                    startLine,
                    lexeme.toString()
                );

                return null;
            }

            while (isDigit(currentChar)) {

                lexeme.append((char) currentChar);

                readChar();
            }

            return new Token(
                ++tokenIndex,
                startLine,
                lexeme.toString(),
                42,
                "float-value"
            );
        }

        return new Token(
            ++tokenIndex,
            startLine,
            lexeme.toString(),
            41,
            "integer-value"
        );
    }

    private void printToken(Token token) {

        if (token != null) {

            System.out.printf(
                "%-6d %-6d %-20s %-6d %s%n",
                token.getIndex(),
                token.getLine(),
                token.getLexeme(),
                token.getId(),
                token.getType()
            );
        }
    }

    public void testTokens() throws IOException {

        while (currentChar != -1) {

            if (isLetter(currentChar)) {

                printToken(scanName());

            } else if (isDigit(currentChar)) {

                printToken(scanNumber());

            } else if (currentChar == '.'
                    && nextChar == '.') {

                int startLine = line;

                readChar();
                readChar();

                printToken(
                    new Token(
                        ++tokenIndex,
                        startLine,
                        "..",
                        65,
                        "special symbol"
                    )
                );

            } else {

                readChar();
            }
        }
    }

    public void close() throws IOException {

        reader.close();
    }
}