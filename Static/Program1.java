public class Program1 {
    static int staticNumber = 10;
    static String staticText = "Static field";
    int instanceNumber = 20;
    String instanceText = "Instance field";

    static void firstStaticMethod() { System.out.println("First static method: " + staticNumber); }
    static void secondStaticMethod() { System.out.println("Second static method: " + staticText); }
    void firstInstanceMethod() { System.out.println("First instance method: " + instanceNumber); }
    void secondInstanceMethod() { System.out.println("Second instance method: " + instanceText); }

    public static void main(String[] args) {
        Program1 object = new Program1();
        firstStaticMethod(); secondStaticMethod();
        object.firstInstanceMethod(); object.secondInstanceMethod();
    }
}
