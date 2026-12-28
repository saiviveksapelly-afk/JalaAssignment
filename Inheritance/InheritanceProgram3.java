public class InheritanceProgram3 {
    static class A { void show(){System.out.println("A implementation");} }
    static class B extends A { @Override void show(){System.out.println("B implementation");} }
    static class C extends B { @Override void show(){System.out.println("C implementation");} }
    public static void main(String[] args) {
        A referenceToB=new B(); A referenceToC=new C();
        referenceToB.show(); referenceToC.show();
    }
}
