package Interface;
interface FirstAction {
    void perform();
}

interface SecondAction {
    void perform();
}

class ActionRunner implements FirstAction, SecondAction {
    // One implementation satisfies both interfaces because the signatures match.
    public void perform() {
        System.out.println("Shared method implementation called.");
    }
}

public class Program5 {
    public static void main(String[] args) {
        new ActionRunner().perform();
    }
}
