package test;

public class  TwoDArray{

    public static void main(String[] args) {

        // Declare and initialize 2D array
        String[][] data = {
                {"Ajit", "QA"},
                {"Rahul", "Dev"},
                {"Priya", "Tester"}
        };

        // Print using for loop
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + " ");
            }
            System.out.println(); // next row
        }
    }
}