package Interface;
interface Welcome {
    default void greet() {
        System.out.println("Default interface method called.");
    }
}

class WelcomeUser implements Welcome {
    // The default method is inherited without an implementation here.
}

public class Program6 {
    public static void main(String[] args) {
        new WelcomeUser().greet();
    }
}
