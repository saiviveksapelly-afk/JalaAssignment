import java.util.Arrays;
public class Program3 { static int indexOf(int[]a,int v){for(int i=0;i<a.length;i++)if(a[i]==v)return i;return -1;} public static void main(String[]x){int[]a={5,9,2,7};System.out.println(Arrays.toString(a)+" index of 2="+indexOf(a,2));} }
