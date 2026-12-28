import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

// Writes CSV data that can be opened in Microsoft Excel; no third-party library is needed.
public class Program11 {
    public static void main(String[] args) {
        Path file = Path.of("students-output.csv");
        List<String> rows = List.of("ID,Name,Grade", "2001,Asha,A", "2002,Ben,B+");
        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (String row : rows) {
                writer.write(row);
                writer.newLine();
            }
            System.out.println("Excel-compatible CSV written to " + file);
        } catch (IOException e) {
            System.err.println("Could not write CSV file: " + e.getMessage());
        }
    }
}
