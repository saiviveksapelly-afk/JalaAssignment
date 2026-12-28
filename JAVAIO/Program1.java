import java.io.FileInputStream;
import java.io.IOException;

public class Program1 {
    public static void main(String[] args) {
        try (FileInputStream input = new FileInputStream("sample.txt")) {
            int data;
            while ((data = input.read()) != -1) System.out.print((char) data);
        } catch (IOException e) {
            System.err.println("Could not read sample.txt: " + e.getMessage());
        }
    }
}
