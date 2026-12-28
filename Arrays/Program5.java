import java.util.Arrays;
public class Program5 { static int[] remove(int[]a,int v){int c=0;for(int n:a)if(n!=v)c++;int[]r=new int[c];int i=0;for(int n:a)if(n!=v)r[i++]=n;return r;} public static void main(String[]x){System.out.println(Arrays.toString(remove(new int[]{2,5,3,5,8},5)));} }
