import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

public class Program3 {
    public static void main(String[] args) {
        HashSet<String> languages = new HashSet<>(Arrays.asList(
                "Java", "Python", "C", "C++", "JavaScript", "Kotlin", "Go", "Ruby", "Swift", "Rust"));
        System.out.println("Initial set: " + languages);

        System.out.println("Add TypeScript: " + languages.add("TypeScript"));
        System.out.println("Add Java again (duplicate): " + languages.add("Java"));

        System.out.print("Iterating with Iterator: ");
        Iterator<String> iterator = languages.iterator();
        while (iterator.hasNext()) System.out.print(iterator.next() + " ");
        System.out.println();

        System.out.println("Contains Kotlin: " + languages.contains("Kotlin"));
        System.out.println("Set size: " + languages.size());
        System.out.println("Is set empty: " + languages.isEmpty());
        System.out.println("Remove Ruby: " + languages.remove("Ruby"));

        HashSet<String> moreLanguages = new HashSet<>(Arrays.asList("Scala", "Dart"));
        languages.addAll(moreLanguages);
        System.out.println("After addAll: " + languages);
        System.out.println("Contains all added languages: " + languages.containsAll(moreLanguages));
        languages.removeAll(moreLanguages);
        System.out.println("After removeAll: " + languages);
        languages.clear();
        System.out.println("After clear: " + languages);
        System.out.println("Is set empty now: " + languages.isEmpty());
    }
}
