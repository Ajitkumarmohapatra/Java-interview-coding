package problemsolving;

import java.util.Scanner;

public class OddEvenNumber {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("please Enter a number :");
		int number=sc.nextInt();
		if(number % 2==0) {
			System.out.println("The number is Even :"+number);
		}else {
			System.out.println("The number is odd :"+number);
		}
		
		sc.close();
	}

}
