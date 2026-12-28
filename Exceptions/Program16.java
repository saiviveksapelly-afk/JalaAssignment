public class Program16 {
    public static void main(String[] args) {
        try {
            int number = Integer.parseInt("not-a-number");
            System.out.println(number);
        } catch (NumberFormatException e) {
            System.out.println("Generated NumberFormatException: " + e.getMessage());
        }
    }
}
