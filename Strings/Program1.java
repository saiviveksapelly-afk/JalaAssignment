public class Program1 {
    public static void main(String[] args) {
        String literal = "Hello Java";
        String fromCharacters = new String(new char[] {'J', 'a', 'v', 'a'});
        String fromBytes = new String(new byte[] {72, 105});
        System.out.println("Literal: " + literal);
        System.out.println("Character array: " + fromCharacters);
        System.out.println("Byte array: " + fromBytes);
    }
}
