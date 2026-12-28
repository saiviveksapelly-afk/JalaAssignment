public class Program2 {
    int number = 25;
    String text = "Instance data";

    static void printInstanceVariables() {
        Program2 object = new Program2();
        System.out.println("number: " + object.number);
        System.out.println("text: " + object.text);
    }
    public static void main(String[] args) {
        printInstanceVariables();
    }
}
