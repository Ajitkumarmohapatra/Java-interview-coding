package collection;

import java.util.LinkedList;

public class LinkedListMethods {

    public static void main(String[] args) {

        LinkedList<Object> list = new LinkedList<>();

        // addFirst()
        list.addFirst("Java");

        // addLast()
        list.addLast(100);
        System.out.println(list);
        list.addLast('A');
        list.addLast(true);

        System.out.println("After adding first and last method");
        System.out.println(list);
        // getFirst()
        System.out.println("First Element is: " + list.getFirst());
        // getLast()
        System.out.println("Last Element is: " + list.getLast());
        // removeFirst()
        list.removeFirst();
        System.out.println("After removeFirst()");
        System.out.println(list);
        // removeLast()
        list.removeLast();
        System.out.println("After removeLast()"+list);

    }
}
