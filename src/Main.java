public class Main {

    public static void main(String[] args) {

        
        System.out.println(TokenTable.getReservedWordId("begin"));
        System.out.println(TokenTable.getReservedWordId("BEGIN"));
        System.out.println(TokenTable.getReservedWordId("count"));

        
        System.out.println(TokenTable.getStandardIdentifierId("put_line"));
        System.out.println(TokenTable.getStandardIdentifierId("PUT_LINE"));

        
        System.out.println(TokenTable.getSpecialSymbolId(":="));
        System.out.println(TokenTable.getSpecialSymbolId(".."));
        System.out.println(TokenTable.getSpecialSymbolId("++"));

        
        Token token = new Token(1, 1, "Main", 40, "name");

        System.out.println(token.getIndex());
        System.out.println(token.getLine());
        System.out.println(token.getLexeme());
        System.out.println(token.getId());
        System.out.println(token.getType());
    }
}