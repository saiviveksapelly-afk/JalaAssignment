public class Program4 {
    void showMessage() {
        System.out.println("Instance method called from a static method.");
    }
    static void callInstanceMethod() {
        Program4 object = new Program4();
        object.showMessage();
    }
    public static void main(String[] args) {
        callInstanceMethod();
    }
}
