public class Program8 {
    public static void main(String[] args) {
        String text = "Java Programming";
        System.out.println("equalsIgnoreCase: " + text.equalsIgnoreCase("java programming"));
        System.out.println("startsWith Java: " + text.startsWith("Java"));
        System.out.println("endsWith ing: " + text.endsWith("ing"));
        System.out.println("compareTo Java: " + text.compareTo("Java"));
    }
}
