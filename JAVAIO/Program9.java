import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Program9 {
    public static void main(String[] args) {
        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream("app.properties")) {
            properties.load(input);
            properties.forEach((key, value) -> System.out.println(key + " = " + value));
        } catch (IOException e) {
            System.err.println("Could not read app.properties: " + e.getMessage());
        }
    }
}
