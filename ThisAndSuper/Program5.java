class Parent {
    Parent() {
        System.out.println("Parent constructor called with super()");
    }
}

class Child extends Parent {
    Child() {
        super();
        System.out.println("Child constructor");
    }
}

public class Program5 {
    public static void main(String[] args) {
        new Child();
    }
}
