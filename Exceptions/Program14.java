import java.lang.reflect.Method;

public class Program14 {
    public static void main(String[] args) {
        try {
            Method method = String.class.getDeclaredMethod("methodThatDoesNotExist");
            System.out.println(method);
        } catch (NoSuchMethodException e) {
            System.out.println("Generated NoSuchMethodException: " + e.getMessage());
        }
    }
}
