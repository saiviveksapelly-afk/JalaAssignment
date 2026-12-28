public class InheritanceProgram2 {
    static class A { void aFirst(){System.out.println("A method 1");} void aSecond(){System.out.println("A method 2");} void show(){System.out.println("A show");} }
    static class B extends A { void bFirst(){System.out.println("B method 1");} void bSecond(){System.out.println("B method 2");} @Override void show(){System.out.println("B show");} }
    static class C extends B { void cFirst(){System.out.println("C method 1");} void cSecond(){System.out.println("C method 2");} @Override void show(){System.out.println("C show");} }
    public static void main(String[] args) {
        A a=new A(); B b=new B(); C c=new C();
        a.aFirst(); a.aSecond(); a.show();
        b.aFirst(); b.aSecond(); b.bFirst(); b.bSecond(); b.show();
        c.aFirst(); c.aSecond(); c.bFirst(); c.bSecond(); c.cFirst(); c.cSecond(); c.show();
    }
}
