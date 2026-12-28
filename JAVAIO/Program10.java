import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// Reads a CSV file that can be opened in Microsoft Excel; no third-party library is needed.
public class Program10 {
    public static void main(String[] args) {
        Path file = Path.of("students.csv");
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String row;
            while ((row = reader.readLine()) != null) {
                String[] columns = row.split(",", -1);
                System.out.println("ID: " + columns[0] + ", Name: " + columns[1] + ", Grade: " + columns[2]);
            }
        } catch (IOException e) {
            System.err.println("Could not read students.csv: " + e.getMessage());
        }
    }
}
