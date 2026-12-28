import java.util.*;
public class Program10 { static Set<Integer> duplicates(int[]a){Set<Integer>s=new HashSet<>(),d=new LinkedHashSet<>();for(int n:a)if(!s.add(n))d.add(n);return d;} public static void main(String[]x){int[]a={2,4,2,7,4,8};System.out.println(Arrays.toString(a)+" duplicates="+duplicates(a));} }
