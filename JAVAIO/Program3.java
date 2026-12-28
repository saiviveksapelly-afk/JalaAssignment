import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Program3 {
    public static void main(String[] args) {
        try (BufferedInputStream input = new BufferedInputStream(new FileInputStream("sample.txt"))) {
            byte[] buffer = new byte[1024];
            int count;
            while ((count = input.read(buffer)) != -1) {
                System.out.print(new String(buffer, 0, count, StandardCharsets.UTF_8));
            }
        } catch (IOException e) {
            System.err.println("Could not read sample.txt: " + e.getMessage());
        }
    }
}
