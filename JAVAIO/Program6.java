import java.io.FileWriter;
import java.io.IOException;

public class Program6 {
    public static void main(String[] args) {
        String text = "This text was written using FileWriter.";
        try (FileWriter writer = new FileWriter("file-writer.txt")) {
            writer.write(text);
            System.out.println("Text written to file-writer.txt");
        } catch (IOException e) {
            System.err.println("Could not write file: " + e.getMessage());
        }
    }
}
