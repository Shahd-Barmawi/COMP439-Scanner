public class Token {

    private final int index;
    private final int line;
    private final String lexeme;
    private final int id;
    private final String type;

    public Token(int index, int line, String lexeme,
                 int id, String type) {

        this.index = index;
        this.line = line;
        this.lexeme = lexeme;
        this.id = id;
        this.type = type;
    }

    public int getIndex() {
        return index;
    }

    public int getLine() {
        return line;
    }

    public String getLexeme() {
        return lexeme;
    }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }
}