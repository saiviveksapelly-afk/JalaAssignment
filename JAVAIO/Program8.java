import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Program8 {
    public static void main(String[] args) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("buffered-writer.txt"))) {
            writer.write("First line written using BufferedWriter.");
            writer.newLine();
            writer.write("Second line.");
            System.out.println("Text written to buffered-writer.txt");
        } catch (IOException e) {
            System.err.println("Could not write file: " + e.getMessage());
        }
    }
}
