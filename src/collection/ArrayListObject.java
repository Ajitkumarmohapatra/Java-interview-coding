package collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListObject{

    public static void main(String[] args) {

        List<Object> list = new ArrayList<>();

        // add()
        list.add("Ajit");
        list.add(101);
        list.add('A');
        list.add(true);
        list.add(99.99);

        System.out.println("After add(): " + list);

        // add(index, element)
        list.add(2, "Java");

        System.out.println("After add(index,element): " + list);

        // get()
        System.out.println("get(0): " + list.get(0));

        // set() replace at index 1 
        list.set(1, 500);

        System.out.println("After set(): " + list);

        // contains()
        System.out.println("contains(Java): "+ list.contains("Java"));

        // indexOf()
        System.out.println("indexOf(Java): "+ list.indexOf("Java"));

        // lastIndexOf()
        list.add("Java");

        System.out.println("lastIndexOf(Java): "+ list.lastIndexOf("Java"));

        // size()
        System.out.println("size(): "+ list.size());

        // isEmpty()
        System.out.println("isEmpty(): "+ list.isEmpty());

        // iterator()
        System.out.println("\niterator():");

        Iterator<Object> it = list.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // remove(Object)
        list.remove("Java");

        System.out.println("\nAfter remove(Object): "
                + list);

        // remove(index)
        list.remove(0);

        System.out.println("After remove(index): "
                + list);

        // clear()
        list.clear();

        System.out.println("After clear(): "
                + list);

        // isEmpty() after clear
        System.out.println("isEmpty(): "
                + list.isEmpty());
    }
}
