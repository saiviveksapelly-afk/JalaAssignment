public class Program3 {
    static int count = 7;
    static String message = "Shared static data";

    void printStaticVariables() {
        System.out.println("count: " + count);
        System.out.println("message: " + message);
    }
    public static void main(String[] args) {
        new Program3().printStaticVariables();
    }
}
