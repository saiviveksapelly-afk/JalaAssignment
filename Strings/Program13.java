public class Program13 {
    public static void main(String[] args) {
        Integer number = 456;
        String text = number.toString();
        String alsoText = Integer.toString(number);
        System.out.println("Using object toString: " + text);
        System.out.println("Using Integer.toString: " + alsoText);
    }
}
