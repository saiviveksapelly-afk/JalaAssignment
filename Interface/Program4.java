package Interface;
interface Printable {
    void print();
}

interface Showable {
    void show();
}

class Document implements Printable, Showable {
    public void print() { System.out.println("Printing document."); }
    public void show() { System.out.println("Showing document."); }
}

public class Program4 {
    public static void main(String[] args) {
        Document document = new Document();
        document.print();
        document.show();
    }
}
