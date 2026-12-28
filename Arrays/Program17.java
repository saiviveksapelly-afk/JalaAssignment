import java.util.Arrays;
public class Program17 { static boolean containsBoth(int[]a,int x,int y){boolean first=false,second=false;for(int n:a){if(n==x)first=true;if(n==y)second=true;}return first&&second;} public static void main(String[]x){int[]a={12,7,23,5};System.out.println(Arrays.toString(a)+" contains 12 and 23="+containsBoth(a,12,23));} }
