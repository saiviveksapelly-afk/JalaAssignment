package Interface;
interface BasicDevice {
    void start();
}

interface SmartDevice extends BasicDevice {
    void connectToNetwork();
}

class Phone implements SmartDevice {
    public void start() { System.out.println("Phone started."); }
    public void connectToNetwork() { System.out.println("Phone connected to network."); }
}

public class Program7 {
    public static void main(String[] args) {
        Phone phone = new Phone();
        phone.start();
        phone.connectToNetwork();
    }
}
