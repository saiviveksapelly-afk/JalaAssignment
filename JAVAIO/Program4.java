import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Program4 {
    public static void main(String[] args) {
        String text = "This text was written using BufferedOutputStream.";
        try (BufferedOutputStream output = new BufferedOutputStream(new FileOutputStream("buffered-output.txt"))) {
            output.write(text.getBytes(StandardCharsets.UTF_8));
            System.out.println("Text written to buffered-output.txt");
        } catch (IOException e) {
            System.err.println("Could not write file: " + e.getMessage());
        }
    }
}
