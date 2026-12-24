import java.io.FileReader;
import java.io.IOException;

public class LexicalAnalyzer {

    private final FileReader reader;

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
        if (currentChar == '\n'
                || (currentChar == '\r' && nextChar != '\n')) {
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

    private boolean isWhitespace(int ch) {

        return ch == ' '
                || ch == '\t'
                || ch == '\n'
                || ch == '\r';
    }

    private boolean isOperator(int ch) {

        return ch == '+'
                || ch == '-'
                || ch == '*'
                || ch == '/'
                || ch == '='
                || ch == '<'
                || ch == '>'
                || ch == '!'
                || ch == '&'
                || ch == '|';
    }

    private void reportError(String code, int errorLine,
            String lexeme) {

        System.out.println(
                "Error " + code
                        + " | Line: " + errorLine
                        + " | Symbol: " + lexeme);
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
                    "reserved word");
        }

        id = TokenTable.getStandardIdentifierId(word);

        if (id != null) {

            return new Token(
                    ++tokenIndex,
                    startLine,
                    word,
                    id,
                    "standard identifier");
        }

        return new Token(
                ++tokenIndex,
                startLine,
                word,
                40,
                "name");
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
                        lexeme.toString());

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
                    "float-value");
        }

        return new Token(
                ++tokenIndex,
                startLine,
                lexeme.toString(),
                41,
                "integer-value");
    }

    private Token scanSymbol() throws IOException {

        int startLine = line;

        String first = String.valueOf((char) currentChar);

        if (nextChar != -1) {

            String pair = first + (char) nextChar;

            Integer pairId = TokenTable.getSpecialSymbolId(pair);

            if (pairId != null) {

                readChar();
                readChar();

                return new Token(
                        ++tokenIndex,
                        startLine,
                        pair,
                        pairId,
                        "special symbol");
            }

            if (isOperator(currentChar)
                    && isOperator(nextChar)) {

                reportError("E5", startLine, pair);

                readChar();
                readChar();

                return null;
            }
        }

        Integer id = TokenTable.getSpecialSymbolId(first);

        readChar();

        if (id != null) {

            return new Token(
                    ++tokenIndex,
                    startLine,
                    first,
                    id,
                    "special symbol");
        }

        reportError("E1", startLine, first);

        return null;
    }

    private void skipComment() throws IOException {

        while (currentChar != '\n'
                && currentChar != '\r'
                && currentChar != -1) {

            readChar();
        }
    }

    public Token getToken() throws IOException {

        while (currentChar != -1) {

            if (isWhitespace(currentChar)) {

                readChar();

                continue;
            }

            if (currentChar == '-' && nextChar == '-') {

                skipComment();

                continue;
            }

            Token token;

            if (isLetter(currentChar)) {

                token = scanName();

            } else if (isDigit(currentChar)) {

                token = scanNumber();

            } else {

                token = scanSymbol();
            }

            if (token != null) {

                return token;
            }
        }

        return null;
    }

    public void close() throws IOException {

        reader.close();
    }
}