import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class Program1 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>(Arrays.asList(
                "Asha", "Ben", "Chloe", "Dev", "Esha", "Finn", "Gia", "Hari", "Ira", "Jay"));
        System.out.println("Initial list: " + names);

        names.add("Kiran");
        System.out.println("After adding an element: " + names);

        System.out.print("Iterating with Iterator: ");
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) System.out.print(iterator.next() + " ");
        System.out.println();

        names.add(2, "Liam");
        System.out.println("After adding at index 2: " + names);
        names.remove("Ben");
        names.remove(0);
        System.out.println("After removing a value and index 0: " + names);
        names.set(1, "Mina");
        System.out.println("After updating index 1: " + names);
        System.out.println("Index 1 contains: " + names.get(1));
        System.out.println("Element at index 2: " + names.get(2));
        System.out.println("List size: " + names.size());
        System.out.println("Contains Gia: " + names.contains("Gia"));
        names.clear();
        System.out.println("After removing all elements: " + names);
    }
}
