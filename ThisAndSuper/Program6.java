class Parent {
    String label = "parent field";
    void show() {
        System.out.println("Parent show method");
    }
}

class Child extends Parent {
    String label = "child field";
    void demonstrateKeywordsInMethods() {
        System.out.println("this.label: " + this.label);
        System.out.println("super.label: " + super.label);
        this.showOwnMessage();
        super.show();
    }
    void showOwnMessage() {
        System.out.println("Child show method, called with this");
    }
}

public class Program6 {
    public static void main(String[] args) {
        new Child().demonstrateKeywordsInMethods();
    }
}
