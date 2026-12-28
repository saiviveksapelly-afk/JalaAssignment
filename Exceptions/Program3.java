import java.io.IOException;

public class Program3 {
    static void riskyOperation() throws IOException {
        throw new IOException("Exception passed to the caller");
    }
    public static void main(String[] args) throws IOException {
        // No try-catch here; main declares that the exception can propagate.
        riskyOperation();
    }
}
