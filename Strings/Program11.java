import java.util.Arrays;

public class Program11 {
    public static void main(String[] args) {
        String csv = "red,green,blue";
        String[] colors = csv.split(",");
        System.out.println(Arrays.toString(colors));
        for (String color : colors) System.out.println(color);
    }
}
