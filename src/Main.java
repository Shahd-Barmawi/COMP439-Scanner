import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        try {

            LexicalAnalyzer scanner =
                    new LexicalAnalyzer("tests/numbers.txt");

            System.out.printf(
                "%-6s %-6s %-20s %-6s %s%n",
                "Index", "Line", "Token", "ID", "Type"
            );

            scanner.testTokens();

            scanner.close();

        } catch (IOException e) {

            System.out.println(e.getMessage());
        }
    }
}