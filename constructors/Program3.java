class ConstructorAccess {
    public ConstructorAccess(String value) {
        System.out.println("Public constructor: " + value);
    }
    protected ConstructorAccess(int value) {
        System.out.println("Protected constructor: " + value);
    }
    ConstructorAccess(double value) {
        System.out.println("Default-access constructor: " + value);
    }
    private ConstructorAccess(boolean value) {
        System.out.println("Private constructor: " + value);
    }
    static ConstructorAccess createWithPrivateConstructor() {
        return new ConstructorAccess(true);
    }
}

public class Program3 {
    public static void main(String[] args) {
        new ConstructorAccess("visible everywhere");
        new ConstructorAccess(10);
        new ConstructorAccess(2.5);
        ConstructorAccess.createWithPrivateConstructor();
    }
}
