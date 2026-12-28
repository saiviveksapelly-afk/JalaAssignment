import java.io.IOException;

public class Program12 {
    public static void main(String[] args) {
        try {
            throw new IOException("Demonstration IOException");
        } catch (IOException e) {
            System.out.println("Generated IOException: " + e.getMessage());
        }
    }
}
