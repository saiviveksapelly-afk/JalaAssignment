public class Program6 {
    static int staticNumber = 100;
    static String staticText = "Static value";
    int instanceNumber = 200;
    String instanceText = "Instance value";

    public static void main(String[] args) {
        Program6 object = new Program6();
        System.out.println("Static number: " + staticNumber);
        System.out.println("Static text: " + staticText);
        System.out.println("Instance number: " + object.instanceNumber);
        System.out.println("Instance text: " + object.instanceText);
    }
}
