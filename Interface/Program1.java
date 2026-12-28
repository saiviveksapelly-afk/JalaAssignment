package Interface;
interface Greeting {
    void sayHello();
}

class Greeter implements Greeting {
    public void sayHello() {
        System.out.println("Hello from the implemented interface method.");
    }
}

public class Program1 {
    public static void main(String[] args) {
        new Greeter().sayHello();
    }
}
