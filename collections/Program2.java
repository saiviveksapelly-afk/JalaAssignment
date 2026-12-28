import java.util.HashMap;
import java.util.Map;

public class Program2 {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();
        students.put(1001, "Asha");
        students.put(1002, "Ben");
        students.put(1003, "Chloe");
        students.put(1004, "Dev");
        students.put(1005, "Esha");
        students.put(1006, "Finn");
        students.put(1007, "Gia");
        students.put(1008, "Hari");
        students.put(1009, "Ira");
        students.put(1010, "Jay");
        System.out.println("Students: " + students);

        students.put(1011, "Kiran");
        System.out.println("After inserting a mapping: " + students);
        System.out.println("Student with ID 1003: " + students.get(1003));

        HashMap<Integer, String> clone = (HashMap<Integer, String>) students.clone();
        System.out.println("Cloned map: " + clone);
        System.out.println("Contains key 1005: " + students.containsKey(1005));
        System.out.println("Contains value Gia: " + students.containsValue("Gia"));
        System.out.println("Is map empty: " + students.isEmpty());
        System.out.println("Map size: " + students.size());

        System.out.println("Keys (keySet): " + students.keySet());
        System.out.print("Keys (iteration): ");
        for (Integer id : students.keySet()) System.out.print(id + " ");
        System.out.println();

        students.remove(1004, "Dev");
        System.out.println("After removing ID 1004 and its matching value: " + students);
        Map<Integer, String> anotherMap = new HashMap<>();
        anotherMap.putAll(students);
        System.out.println("Copied map: " + anotherMap);
    }
}
