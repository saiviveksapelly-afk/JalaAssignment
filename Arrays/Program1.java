import java.util.Arrays;
public class Program1 { static int sum(int[] a){int s=0; for(int n:a)s+=n; return s;} public static void main(String[]x){int[] a={2,4,6,8}; System.out.println(Arrays.toString(a)+" sum="+sum(a));} }
