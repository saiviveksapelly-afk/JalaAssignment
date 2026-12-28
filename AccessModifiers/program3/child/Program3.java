package program3.child;

import program3.base.ProtectedExample;

class ProtectedChild extends ProtectedExample {
    void accessProtectedMembers() {
        System.out.println(message);
        showMessage();
    }
}

class UnrelatedClass {
    void tryAccess(ProtectedExample example) {
        // These are illegal from an unrelated class in a different package:
        // System.out.println(example.message);
        // example.showMessage();
        System.out.println("An unrelated class in another package cannot access protected members.");
    }
}

public class Program3 {
    public static void main(String[] args) {
        new ProtectedChild().accessProtectedMembers();
        new UnrelatedClass().tryAccess(new ProtectedExample());
    }
}
