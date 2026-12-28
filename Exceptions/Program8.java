public class Program8 {
    public static void main(String[] args) {
        try {
            int result = 25 % 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Generated ArithmeticException: " + e.getMessage());
        }
    }
}
