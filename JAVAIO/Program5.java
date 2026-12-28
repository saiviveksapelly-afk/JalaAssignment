import java.io.FileReader;
import java.io.IOException;

public class Program5 {
    public static void main(String[] args) {
        try (FileReader reader = new FileReader("sample.txt")) {
            int character;
            while ((character = reader.read()) != -1) System.out.print((char) character);
        } catch (IOException e) {
            System.err.println("Could not read sample.txt: " + e.getMessage());
        }
    }
}
