public class Program4 {
    public static void main(String[] args) {
        try {
            int[] values = {1, 2, 3};
            System.out.println(values[5]);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic problem: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index problem: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Other problem: " + e.getMessage());
        }
    }
}
