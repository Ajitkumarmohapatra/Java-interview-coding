package test;

class Calculator {

    
    public int add(int a, int b) {
        return a + b;
    }
    public int add(int a, int b, int c) {
        return a + b + c;
    } 
    public double add(double a, double b) {
        return a + b;
    }
}
public class overloading {
    public static void main(String[] args) {

        Calculator obj = new Calculator();

        System.out.println(obj.add(10, 21));        
        System.out.println(obj.add(10, 25, 30));    
        System.out.println(obj.add(10.5, 20.5));    
    }
}