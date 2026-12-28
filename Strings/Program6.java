public class Program6 {
    public static void main(String[] args) {
        String email = "student@example.com";
        System.out.println("Valid email shape: " + email.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$"));
        System.out.println("Digits only: " + "12345".matches("\\d+"));
    }
}
