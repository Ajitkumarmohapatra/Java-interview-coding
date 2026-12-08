package operators;

public class ComparisionOperators {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;

        // Greater than
        System.out.println("a > b: " + (a > b));  //false  

        // Less than
        System.out.println("a < b: " + (a < b));   // false

        // Greater than or equal to
        System.out.println("a >= b: " + (a >= b)); // true

        // Less than or equal to
        System.out.println("a <= b: " + (a <= b)); // true

        // Not equal to
        System.out.println("a != b: " + (a != b)); // false

        // Equal to (for reference)
        System.out.println("a == b: " + (a == b)); // true
    }
}