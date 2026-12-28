import java.util.*;
public class Program12 { static int[] unique(int[]a){Set<Integer>s=new LinkedHashSet<>();for(int n:a)s.add(n);int[]r=new int[s.size()];int i=0;for(int n:s)r[i++]=n;return r;} public static void main(String[]x){int[]a={2,4,2,7,4};System.out.println(Arrays.toString(unique(a)));} }
