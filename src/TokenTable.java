import java.util.HashMap;
import java.util.Locale;

public class TokenTable {

    private static final HashMap<String, Integer> reservedWords
            = new HashMap<>();

    private static final HashMap<String, Integer> standardIdentifiers
            = new HashMap<>();

    private static final HashMap<String, Integer> specialSymbols
            = new HashMap<>();

    static {

        // Reserved Words
        reservedWords.put("procedure", 1);
        reservedWords.put("is", 2);
        reservedWords.put("begin", 3);
        reservedWords.put("end", 4);
        reservedWords.put("constant", 5);
        reservedWords.put("integer", 6);
        reservedWords.put("float", 7);
        reservedWords.put("boolean", 8);
        reservedWords.put("null", 9);
        reservedWords.put("if", 10);
        reservedWords.put("then", 11);
        reservedWords.put("elsif", 12);
        reservedWords.put("else", 13);
        reservedWords.put("while", 14);
        reservedWords.put("loop", 15);
        reservedWords.put("for", 16);
        reservedWords.put("in", 17);
        reservedWords.put("mod", 18);
        reservedWords.put("rem", 19);
        reservedWords.put("true", 20);
        reservedWords.put("false", 21);

        // Standard Identifiers
        standardIdentifiers.put("get", 30);
        standardIdentifiers.put("put", 31);
        standardIdentifiers.put("put_line", 32);

        // Special Symbols
        specialSymbols.put("+", 50);
        specialSymbols.put("-", 51);
        specialSymbols.put("*", 52);
        specialSymbols.put("/", 53);
        specialSymbols.put("=", 54);
        specialSymbols.put("/=", 55);
        specialSymbols.put("<", 56);
        specialSymbols.put("<=", 57);
        specialSymbols.put(">", 58);
        specialSymbols.put(">=", 59);
        specialSymbols.put(":=", 60);
        specialSymbols.put(":", 61);
        specialSymbols.put(";", 62);
        specialSymbols.put(",", 63);
        specialSymbols.put(".", 64);
        specialSymbols.put("..", 65);
        specialSymbols.put("(", 66);
        specialSymbols.put(")", 67);
    }

    public static Integer getReservedWordId(String word) {
        return reservedWords.get(word.toLowerCase(Locale.ROOT));
    }

    public static Integer getStandardIdentifierId(String word) {
        return standardIdentifiers.get(word.toLowerCase(Locale.ROOT));
    }

    public static Integer getSpecialSymbolId(String symbol) {
        return specialSymbols.get(symbol);
    }
}