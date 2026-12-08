package collection;



import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetObject {

    public static void main(String[] args) {

        // Create Set
        Set<Object> data = new HashSet<>();

        // Add different data types
        data.add("Ajit");      // String
        data.add(100);         // Integer
        data.add(9.99);       // Double
        data.add('A');         // Character
        data.add(true);        // Boolean
        data.add(null);        // Null

        // Duplicate values (will not be added)
        data.add("Ajit");
        data.add(100);

        // Print Set
        System.out.println("Set Elements:");
        System.out.println(data);

        // Add new element
        data.add("Rahul");

        // Using Iterator
        System.out.println("Using Iterator:");

        Iterator<Object> itr = data.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // Search element
        System.out.println("Check if 'Ajit' exists:");

        if (data.contains("Ajit")) {
            System.out.println("Ajit Found");
        } else {
            System.out.println("Ajit Not Found");
        }

        // Remove element
        data.remove("Ajit");

        // Print after removal
        System.out.println("After Removing Ajit:");

        for (Object value : data) {
            System.out.println(value);
        }

        // Size of Set
        System.out.println("Size of Set: " + data.size());

        // Check if Set is empty
        System.out.println("Is Set Empty? " + data.isEmpty());
    }
}
