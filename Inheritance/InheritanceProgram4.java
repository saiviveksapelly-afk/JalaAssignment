public class InheritanceProgram4 {
    static class A { String label="A field"; void show(){System.out.println("A method");} }
    static class B extends A { String label="B field"; @Override void show(){System.out.println("B method");} }
    static class C extends B { String label="C field"; @Override void show(){System.out.println("C method");} }
    public static void main(String[] args) {
        A a=new A(); B b=new B(); C c=new C();
        System.out.println("A object field: "+a.label); a.show();
        System.out.println("B object field: "+b.label); b.show();
        System.out.println("C object field: "+c.label); c.show();
    }
}
