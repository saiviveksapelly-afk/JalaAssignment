class Parent {
    protected String department = "Engineering";
    protected int floor = 3;
}

class Child extends Parent {
    void printParentMembers() {
        System.out.println("Parent department: " + super.department);
        System.out.println("Parent floor: " + super.floor);
    }
}

public class Program2 {
    public static void main(String[] args) {
        new Child().printParentMembers();
    }
}
