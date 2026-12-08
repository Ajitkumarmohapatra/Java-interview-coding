package methods;

class Calculator {

    void operations(int a, int b) {
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));

        if (b != 0) {
            System.out.println("Division: " + (a / b));
        } else {
            System.out.println("Division: Cannot divide by zero");
        }
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.operations(20, 10); // passing values
    }
}