package Interface;
class InterfaceAccessDemo {
    private interface HiddenInfo {
        String LABEL = "Private nested interface field";
        void print();
    }

    private static class HiddenInfoPrinter implements HiddenInfo {
        public void print() {
            System.out.println(LABEL);
            System.out.println("Method declared by a private nested interface.");
        }
    }

    static void run() {
        HiddenInfo info = new HiddenInfoPrinter();
        System.out.println(HiddenInfo.LABEL);
        info.print();
    }
}

public class Program9 {
    public static void main(String[] args) {
        InterfaceAccessDemo.run();
    }
}
