package test;

import java.util.Scanner;

public class DynamicTwoDarray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter columns: ");
        int cols = sc.nextInt();
        int[][] table = new int[rows][cols];
        // Taking input
        System.out.println("Enter table values:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                table[i][j] = sc.nextInt();
            }
        }
        // Printing table
        System.out.println("Table is:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(table[i][j] + "\t");
            }
            System.out.println();
        }
        sc.close();
    }
}
