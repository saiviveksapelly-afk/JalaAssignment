class ReusableObject {
    private String value;
    ReusableObject(String value) {
        this.value = value;
        System.out.println("Constructor called once with: " + value);
    }
    void setValue(String value) {
        this.value = value;
    }
    void showValue() {
        System.out.println("Current value: " + value);
    }
}

public class Program5 {
    public static void main(String[] args) {
        ReusableObject object = new ReusableObject("first value");
        object.setValue("updated value");
        object.showValue();
        // Java constructors run when an object is created; they cannot be
        // called again on that same object. Use a method to update its state.
    }
}
