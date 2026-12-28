public class Program9 {
    public static void main(String[] args) {
        try {
            int[] numbers = {10, 20, 30};
            System.out.println(numbers[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Generated ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
    }
}
