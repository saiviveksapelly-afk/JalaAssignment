public class Program7 {
    public static void main(String[] args) {
        String first = "Java";
        String second = new String("Java");
        String third = "java";
        System.out.println("first.equals(second): " + first.equals(second));
        System.out.println("first.equals(third): " + first.equals(third));
    }
}
