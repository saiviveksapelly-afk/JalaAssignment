package Interface;
interface TwoTasks {
    void firstTask();
    void secondTask();
}

abstract class PartialWorker implements TwoTasks {
    public void firstTask() {
        System.out.println("First task implemented in PartialWorker.");
    }
    // secondTask is intentionally left unimplemented, so this class is abstract.
}

class CompleteWorker extends PartialWorker {
    public void secondTask() {
        System.out.println("Second task implemented in CompleteWorker.");
    }
}

public class Program2 {
    public static void main(String[] args) {
        CompleteWorker worker = new CompleteWorker();
        worker.firstTask();
        worker.secondTask();
    }
}
