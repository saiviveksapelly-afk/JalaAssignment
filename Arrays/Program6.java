import java.util.Arrays;
public class Program6 { static int[] copy(int[]a){return Arrays.copyOf(a,a.length);} public static void main(String[]x){int[]a={1,2,3};System.out.println(Arrays.toString(copy(a)));} }
