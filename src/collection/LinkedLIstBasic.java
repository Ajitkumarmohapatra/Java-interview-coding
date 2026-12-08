package collection;

import java.util.LinkedList;

public class LinkedLIstBasic {

    public static void main(String[] args) {

        LinkedList<Object> list = new LinkedList<>();

        // add()
        list.add("Ajit");
        list.add(100);
        list.add('A');
        list.add(true);

        System.out.println("After add(): " + list);

        // get()
        System.out.println("get(0): " + list.get(0));

        // set()
        list.set(1, 500);
        System.out.println("After set(): " + list);
        // contains()
        System.out.println("contains(Ajit): "+ list.contains("Ajit"));
        // size()
        System.out.println("size(): " + list.size());
        // indexOf()
        System.out.println("indexOf(Ajit): "+ list.indexOf("Ajit"));
        // remove()
        list.remove(2); // it will throw  index 2 value 
        System.out.println("After remove(): "+ list);
        // isEmpty()
        System.out.println("isEmpty(): "+ list.isEmpty());
        // clear()
        list.clear();
        System.out.println("After clear(): " + list);
    }
}
