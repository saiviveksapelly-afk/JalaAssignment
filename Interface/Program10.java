package Interface;
interface FieldRules {
    // Interface fields are always public, static, and final implicitly.
    int VALID_FIELD = 42;

    // The following declarations are illegal in an interface:
    // private int privateField = 1;
    // protected int protectedField = 2;
    // Interface fields cannot have private or protected access.
    void show();
}

class FieldRulesExample implements FieldRules {
    public void show() {
        System.out.println("Interface field value: " + VALID_FIELD);
    }
}

public class Program10 {
    public static void main(String[] args) {
        new FieldRulesExample().show();
    }
}
