import java.io.FileReader;
import java.io.IOException;

public class LexicalAnalyzer {

    private FileReader reader;

    private int currentChar;
    private int nextChar;

    private int line = 1;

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

    public void close() throws IOException {

        reader.close();
    }

    // Temporary method for testing file reading
    public void testReading() throws IOException {

        while (currentChar != -1) {

            if (currentChar != '\n' && currentChar != '\r') {

                System.out.println(
                    "Line: " + line
                    + " | Character: " + (char) currentChar
                );
            }

            readChar();
        }
    }
}