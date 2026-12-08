package collection;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapMethods {

    public static void main(String[] args) {

        // Create Map
        Map<Integer, String> map = new HashMap<>();

        // 1. put()
        map.put(101, "Ajit");
        map.put(102, "Rahul");
        map.put(103, "Sameer");

        System.out.println("After put():"+map);
        // 2. get()
        String name = map.get(101);
        System.out.println("get(101): " + name);

        // 3. containsKey()
        System.out.println("containsKey(102): "+ map.containsKey(102));

        // 4. containsValue()
        System.out.println( map.containsValue("Rahul"));

        // 5. keySet()
        Set<Integer> keys = map.keySet();
        System.out.println("keySet(): " + keys);

        // 6. values()
        Collection<String> values = map.values();
        System.out.println("values(): " + values);

        // 7. entrySet()
        System.out.println("using entrySet():");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 8. size()
        System.out.println("size(): " + map.size());

        // 9. isEmpty()
        System.out.println("isEmpty(): " + map.isEmpty());

        // 10. remove()
        map.remove(102);
        System.out.println("After remove(102):"+map);

        // 11. clear()
        map.clear();
        System.out.println("After clear():"+map);

        // Check again
        System.out.println("isEmpty(): " + map.isEmpty());
             
     
    }
}
