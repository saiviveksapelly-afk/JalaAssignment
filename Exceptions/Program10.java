public class Program10 {
    public static void main(String[] args) {
        try {
            Class.forName("missing.example.ClassName");
        } catch (ClassNotFoundException e) {
            System.out.println("Generated ClassNotFoundException: " + e.getMessage());
        }
    }
}
