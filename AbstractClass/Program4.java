abstract class Worker {
    abstract void work();
    void takeBreak() {
        System.out.println("Worker is taking a break.");
    }
}

class Developer extends Worker {
    void work() {
        System.out.println("Developer is writing code.");
    }
    static void createChildAndCallConcreteMethod() {
        Developer developer = new Developer();
        developer.takeBreak();
    }
}

public class Program4 {
    public static void main(String[] args) {
        Developer.createChildAndCallConcreteMethod();
    }
}
