package collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetWithHashSet {

    public static void main(String[] args) {

        Set<Object> set = new HashSet<>();

        // add()
        set.add("Ajit");
        set.add(100);
        set.add('A');
        set.add(true);
        set.add(99.99);

        // Duplicate Values
        set.add("Ajit");
        set.add(100);

        // Null Values
        set.add(null);
        set.add(null);

        System.out.println("After add(): " + set);

        // contains()
        System.out.println("contains(Ajit): "
                + set.contains("Ajit"));

        System.out.println("contains(Java): "
                + set.contains("Java"));

        // size()
        System.out.println("size(): "
                + set.size());

        // isEmpty()
        System.out.println("isEmpty(): "
                + set.isEmpty());

        // iterator()
        System.out.println("iterator():");

        Iterator<Object> it = set.iterator();

        while(it.hasNext())
        {
            System.out.println(it.next());
        }

        // remove()
        set.remove("Ajit");

        System.out.println("After remove(Ajit): "+ set);

        // clear()
        set.clear();

        System.out.println("After clear(): " + set);

        // isEmpty()
        System.out.println("isEmpty(): "+ set.isEmpty());
    }
}
