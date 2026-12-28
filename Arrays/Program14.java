import java.util.*;
public class Program14 { static OptionalInt secondLargest(int[]a){if(a.length<2)return OptionalInt.empty();int[]b=Arrays.copyOf(a,a.length);Arrays.sort(b);return OptionalInt.of(b[b.length-2]);} public static void main(String[]x){System.out.println("Second largest (duplicates count): "+secondLargest(new int[]{3,9,5,9,7}));} }
