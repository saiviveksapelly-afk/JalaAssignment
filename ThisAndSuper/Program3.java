class CurrentClass {
    CurrentClass() {
        this("created by delegating constructor");
        System.out.println("No-argument constructor completed");
    }
    CurrentClass(String message) {
        System.out.println("Argument constructor: " + message);
    }
}

public class Program3 {
    public static void main(String[] args) {
        new CurrentClass();
    }
}
