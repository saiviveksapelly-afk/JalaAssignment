import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Program11 {
    public static void main(String[] args) {
        try (FileInputStream input = new FileInputStream("file-that-does-not-exist.txt")) {
            System.out.println(input.read());
        } catch (FileNotFoundException e) {
            System.out.println("Generated FileNotFoundException: " + e.getMessage());
        } catch (java.io.IOException e) {
            System.out.println("I/O error: " + e.getMessage());
        }
    }
}
