import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        String fileName;

        if (args.length > 0) {

            fileName = args[0];

        } else {

            fileName = "tests/full_test.txt";
        }

        try {

            LexicalAnalyzer scanner =
                    new LexicalAnalyzer(fileName);

            try {

                System.out.printf(
                    "%-6s %-6s %-20s %-6s %s%n",
                    "Index", "Line", "Token", "ID", "Type"
                );

                Token token;

                while ((token = scanner.getToken()) != null) {

                    System.out.printf(
                        "%-6d %-6d %-20s %-6d %s%n",
                        token.getIndex(),
                        token.getLine(),
                        token.getLexeme(),
                        token.getId(),
                        token.getType()
                    );
                }

            } finally {

                scanner.close();
            }

        } catch (IOException e) {

            System.out.println(
                "File error: " + e.getMessage()
            );
        }
    }
}