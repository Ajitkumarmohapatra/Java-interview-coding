package collection;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {

    public static void main(String[] args) {

        Map<Integer, String> students = new HashMap<>();

        students.put(101, "Ajit");
        students.put(102, "Rahul");
        students.put(103, "Sameer");

        System.out.println(students);
        
        String name = students.get(101);
        System.out.println("get(101): " + name);
    //    System.out.println(students);

    }
}
