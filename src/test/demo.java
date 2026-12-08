package test;

class Employee {

   
    private String name;
    private double salary;

   
    public void setName(String name) {
        this.name = name;
    }

   
    public String getName() {
        return name;
    }

  
    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary");
        }
    }

   
    public double getSalary() {
        return salary;
    }
}

public class demo {
    public static void main(String[] args) {

        Employee emp = new Employee();

        // Setting values using setters
        emp.setName("Ajit");
        emp.setSalary(50000);

        // Getting values using getters
        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Employee Salary: " + emp.getSalary());
    }
}