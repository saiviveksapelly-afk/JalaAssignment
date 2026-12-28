import java.util.Arrays;
public class Program8 { static int[] minMax(int[]a){if(a.length==0)throw new IllegalArgumentException("Empty array");int min=a[0],max=a[0];for(int n:a){min=Math.min(min,n);max=Math.max(max,n);}return new int[]{min,max};} public static void main(String[]x){int[]a={8,-2,4,13};System.out.println(Arrays.toString(a)+" min/max="+Arrays.toString(minMax(a)));} }
