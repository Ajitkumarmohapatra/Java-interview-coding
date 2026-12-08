package collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
public class firsttest {
	public static void main(String[] args) {
		 // Create List of Student objects
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "Ajit"));
        students.add(new Student(2, "Rahul"));
        students.add(new Student(3, "Sameer"));

        System.out.println("Using Iterator:");
        Iterator<Student> itr = students.iterator();
        while (itr.hasNext()) {
            Student s = itr.next();
            System.out.println(s.id + " - " + s.name);
        }

        // 🔹 Using for-each loop
        System.out.println("Using for-each:");
        for (Student s : students) {
            System.out.println(s.id + " - " + s.name);
        }
        // 🔹 Search element
        System.out.println("Searching Student with id = 2:");
        for (Student s : students) {
            if (s.id == 2) {
                System.out.println("Found: " + s.name);
            }
        }

        // 🔹 Remove element
        students.remove(1); // removes Rahul

        System.out.println("After Removal:");
        for (Student s : students) {
            System.out.println(s.id + " - " + s.name);
        }
          }
}
