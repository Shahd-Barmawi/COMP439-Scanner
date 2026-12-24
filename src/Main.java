import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        try {

            LexicalAnalyzer scanner =
                    new LexicalAnalyzer("tests/sample.txt");

            scanner.testReading();

            scanner.close();

        } catch (IOException e) {

            System.out.println(e.getMessage());
        }
    }
}