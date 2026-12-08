package collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetClass {

    public static void main(String[] args) {

        // Create Set directly
        Set<String> uniqueNames = new HashSet<>();

        uniqueNames.add("Ajit");
        uniqueNames.add("Rahul");
        uniqueNames.add("Ajit");   // Duplicate
        uniqueNames.add("Sameer");
        uniqueNames.add("Rahul");  // Duplicate

        System.out.println("Set Elements:");
        System.out.println(uniqueNames);

        // Add new element
        uniqueNames.add("Amit");

        // Using Iterator
        System.out.println("Using Iteratorto print the values :");
        Iterator<String> itr = uniqueNames.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // Search element
        System.out.println("Check if Rahul exists:");

        if (uniqueNames.contains("Rahul")) {
            System.out.println("Rahul found");
        } else {
            System.out.println("Rahul not found");
        }

        // Remove element
        uniqueNames.remove("Ajit");

        System.out.println("After Removing Ajit:");

        for (String name : uniqueNames) {
            System.out.println(name);
        }
    }
}