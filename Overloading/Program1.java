public class Program1 {
    static int display(int number) {
        return number;
    }
    static int display(int first, int second) {
        return first + second;
    }
    public static void main(String[] args) {
        System.out.println("One parameter: " + display(7));
        System.out.println("Two parameters: " + display(7, 5));
    }
}
