import java.lang.reflect.Field;

public class Program13 {
    public static void main(String[] args) {
        try {
            Field field = String.class.getDeclaredField("fieldThatDoesNotExist");
            System.out.println(field);
        } catch (NoSuchFieldException e) {
            System.out.println("Generated NoSuchFieldException: " + e.getMessage());
        }
    }
}
