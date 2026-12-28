class PackageExample {
    String message = "Package-private field value";
    void showMessage() {
        System.out.println("Package-private method called.");
    }
}

class SamePackageUser {
    void accessMembers() {
        PackageExample example = new PackageExample();
        System.out.println(example.message);
        example.showMessage();
    }
}

public class Program2 {
    public static void main(String[] args) {
        new SamePackageUser().accessMembers();
    }
}
