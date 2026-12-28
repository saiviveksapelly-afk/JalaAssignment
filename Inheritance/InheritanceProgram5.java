public class InheritanceProgram5 {
    static class A { String label="A field"; }
    static class B extends A { String label="B field"; }
    static class C extends B { String label="C field"; }
    public static void main(String[] args) {
        A refToA=new A(), refToB=new B(), refToC=new C();
        // Fields are selected by reference type, not dispatched at runtime.
        System.out.println("A reference to A object: "+refToA.label);
        System.out.println("A reference to B object: "+refToB.label);
        System.out.println("A reference to C object: "+refToC.label);
    }
}
