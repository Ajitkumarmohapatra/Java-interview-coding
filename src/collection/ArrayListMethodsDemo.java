package collection;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListMethodsDemo {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        // add()
        list.add("Java");
        list.add("Selenium");
        list.add("TestNG");
        System.out.println("After add(): " + list);

        // remove()
        list.remove("TestNG");
        System.out.println("After remove(): " + list);

        // get()
        String value = list.get(0);
        System.out.println("get(0): " + value);

        // set()
        list.set(1, "Docker"); // replace the index no 1
        System.out.println("After set(): " + list);

        // contains()
        boolean result = list.contains("Java");
        System.out.println("contains(Java): " + result);

        // size()
        System.out.println("size(): " + list.size());

        // isEmpty()
        System.out.println("isEmpty(): " + list.isEmpty());

        // iterator()
        System.out.println("iterator():");
        Iterator<String> it = list.iterator();

        while(it.hasNext()) {
            System.out.println(it.next());
        }

        // sort()  arrange elements alphabate to string a--b--j--l....
        list.add("Appium");
        list.sort(null);

        System.out.println("After sort(): " + list);

        // clear()
        list.clear();
        System.out.println("After clear(): " + list);

        // isEmpty() after clear
        System.out.println("isEmpty(): " + list.isEmpty());
    }
}
