import java.sql.SQLException;

public class Program18 {
    public static void main(String[] args) {
        try {
            throw new SQLException("Demonstration SQLException");
        } catch (SQLException e) {
            System.out.println("Generated SQLException: " + e.getMessage());
        }
    }
}
