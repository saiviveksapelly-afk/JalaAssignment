package program4.client;

import program4.library.PublicExample;

public class Program4 {
    public static void main(String[] args) {
        PublicExample example = new PublicExample();
        System.out.println(example.message);
        example.showMessage();
    }
}
