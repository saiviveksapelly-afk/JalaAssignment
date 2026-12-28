import java.util.*;
public class Program11 { static Set<Integer> common(int[]a,int[]b){Set<Integer>s=new HashSet<>(),r=new LinkedHashSet<>();for(int n:b)s.add(n);for(int n:a)if(s.contains(n))r.add(n);return r;} public static void main(String[]x){int[]a={1,2,3,4},b={3,4,5};System.out.println("Common="+common(a,b));} }
