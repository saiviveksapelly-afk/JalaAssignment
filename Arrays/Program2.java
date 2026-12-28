import java.util.Arrays;
public class Program2 { static double average(int[] a){if(a.length==0)throw new IllegalArgumentException("Empty array"); long s=0;for(int n:a)s+=n;return (double)s/a.length;} public static void main(String[]x){int[] a={2,4,6,8};System.out.println(Arrays.toString(a)+" average="+average(a));} }
