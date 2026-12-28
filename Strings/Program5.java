public class Program5 {
    public static void main(String[] args) {
        String text = "Learn Java programming with Java";
        System.out.println("First Java index: " + text.indexOf("Java"));
        System.out.println("Last Java index: " + text.lastIndexOf("Java"));
        System.out.println("Missing word index: " + text.indexOf("Python"));
    }
}
