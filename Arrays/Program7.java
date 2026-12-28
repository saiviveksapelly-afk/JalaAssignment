import java.util.Arrays;
public class Program7 { static int[] insert(int[]a,int p,int v){if(p<0||p>a.length)throw new IndexOutOfBoundsException();int[]r=new int[a.length+1];System.arraycopy(a,0,r,0,p);r[p]=v;System.arraycopy(a,p,r,p+1,a.length-p);return r;} public static void main(String[]x){System.out.println(Arrays.toString(insert(new int[]{1,2,4},2,3)));} }
