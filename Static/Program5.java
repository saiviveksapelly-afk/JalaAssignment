public class Program5 {
    static void showMessage() {
        System.out.println("Static method called from an instance method.");
    }
    void callStaticMethod() {
        showMessage();
    }
    public static void main(String[] args) {
        new Program5().callStaticMethod();
    }
}
