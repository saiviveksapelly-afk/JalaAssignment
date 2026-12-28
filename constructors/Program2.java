class Parent {
    Parent() {
        System.out.println("Parent default constructor");
    }
    Parent(String name) {
        System.out.println("Parent argument constructor: " + name);
    }
}

class Child extends Parent {
    Child() {
        super();
        System.out.println("Child default constructor");
    }
    Child(String name) {
        super(name);
        System.out.println("Child argument constructor");
    }
}

public class Program2 {
    public static void main(String[] args) {
        new Child();
        new Child("Parent name");
    }
}
