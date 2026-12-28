class PrivateExample {
    private String message = "Private field value";
    private void showPrivateMessage() {
        System.out.println("Private method called from its own class.");
    }
    public static void main(String[] args) {
        PrivateExample example = new PrivateExample();
        System.out.println(example.message);
        example.showPrivateMessage();
    }
}

class PrivateChild extends PrivateExample {
    void tryPrivateAccess() {
        // The following are illegal: private members are not accessible in a subclass.
        // System.out.println(message);
        // showPrivateMessage();
        System.out.println("A subclass cannot directly access the private members.");
    }
}

public class Program1 {
    public static void main(String[] args) {
        PrivateExample.main(args);
        new PrivateChild().tryPrivateAccess();
    }
}
