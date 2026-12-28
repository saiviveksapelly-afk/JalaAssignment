import java.util.*;
public class Program13 { static OptionalInt secondLargest(int[]a){Integer max=null,second=null;for(int n:a){if(max==null||n>max){second=max;max=n;}else if(n<max&&(second==null||n>second))second=n;}return second==null?OptionalInt.empty():OptionalInt.of(second);} public static void main(String[]x){System.out.println(secondLargest(new int[]{3,9,5,9,7}));} }
