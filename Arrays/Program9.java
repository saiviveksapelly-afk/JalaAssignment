import java.util.Arrays;
public class Program9 { static void reverse(int[]a){for(int i=0,j=a.length-1;i<j;i++,j--){int t=a[i];a[i]=a[j];a[j]=t;}} public static void main(String[]x){int[]a={1,2,3,4};reverse(a);System.out.println(Arrays.toString(a));} }
