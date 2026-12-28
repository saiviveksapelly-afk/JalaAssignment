public class Program2 {
    static void show(int number) {
        System.out.println("One int parameter: " + number);
    }
    static void show(String text, int count) {
        System.out.println("String and int parameters: " + text + ", " + count);
    }
    public static void main(String[] args) {
        show(12);
        show("Java", 3);
    }
}
