public class InheritanceProgram1 {
    static class A { void aFirst(){System.out.println("A specific method 1");} void aSecond(){System.out.println("A specific method 2");} void show(){System.out.println("A show method");} }
    static class B extends A { void bFirst(){System.out.println("B specific method 1");} void bSecond(){System.out.println("B specific method 2");} @Override void show(){System.out.println("B show method overrides A");} }
    static class C extends B { void cFirst(){System.out.println("C specific method 1");} void cSecond(){System.out.println("C specific method 2");} @Override void show(){System.out.println("C show method overrides B and A");} }
    public static void main(String[] args) { System.out.println("A -> B -> C inheritance hierarchy"); new A().show(); new B().show(); new C().show(); }
}
