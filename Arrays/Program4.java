import java.util.Arrays;
public class Program4 { static boolean contains(int[]a,int v){for(int n:a)if(n==v)return true;return false;} public static void main(String[]x){int[]a={5,9,2,7};System.out.println(Arrays.toString(a)+" contains 9="+contains(a,9));} }
