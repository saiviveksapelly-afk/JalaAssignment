class InvalidAgeException extends Exception {
    InvalidAgeException(String message) { super(message); }
}

public class Program6 {
    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age must be at least 18.");
        System.out.println("Age is valid.");
    }
    public static void main(String[] args) {
        try {
            checkAge(16);
        } catch (InvalidAgeException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        }
    }
}
