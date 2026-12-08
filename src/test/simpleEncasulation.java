package test;

class Employee2 {

    // 🔒 Private variables (data hiding)
    private String name;
    private double salary;

    // 🟢 Simple Setter (no condition)
    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // 🔍 Getter methods
    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

public class simpleEncasulation {
    public static void main(String[] args) {

        Employee2 emp = new Employee2();

        // Setting values
        emp.setName("Ajit Mohapatra");
        emp.setSalary(100);

        // Getting values
        System.out.println("Name: " + emp.getName());
        System.out.println("Salary: " + emp.getSalary());
    }
}