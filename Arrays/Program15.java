import java.util.Arrays;
public class Program15 { public static void main(String[]x){int[]a={1,2,3,4,5,6};int even=0;for(int n:a)if(n%2==0)even++;System.out.println(Arrays.toString(a)+" even="+even+" odd="+(a.length-even));} }
