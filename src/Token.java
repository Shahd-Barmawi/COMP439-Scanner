public class Token {

    private int index;
    private int line;
    private String lexeme;
    private int id;
    private String type;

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