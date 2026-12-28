package Interface;
interface Message {
    void display();
}

class MessagePrinter implements Message {
    public void display() {
        System.out.println("Called through an interface reference.");
    }
}

public class Program3 {
    public static void main(String[] args) {
        Message message = new MessagePrinter();
        message.display();
    }
}
