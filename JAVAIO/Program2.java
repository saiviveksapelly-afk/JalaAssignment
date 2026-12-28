import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Program2 {
    public static void main(String[] args) {
        String text = "This text was written using FileOutputStream.";
        try (FileOutputStream output = new FileOutputStream("output-stream.txt")) {
            output.write(text.getBytes(StandardCharsets.UTF_8));
            System.out.println("Text written to output-stream.txt");
        } catch (IOException e) {
            System.err.println("Could not write file: " + e.getMessage());
        }
    }
}
