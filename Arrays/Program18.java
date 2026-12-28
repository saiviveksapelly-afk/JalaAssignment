import java.util.*;
public class Program18 { static int[] removeDuplicates(int[]a){Set<Integer>s=new LinkedHashSet<>();for(int n:a)s.add(n);int[]r=new int[s.size()];int i=0;for(int n:s)r[i++]=n;return r;} public static void main(String[]x){System.out.println(Arrays.toString(removeDuplicates(new int[]{8,3,8,1,3})));} }
