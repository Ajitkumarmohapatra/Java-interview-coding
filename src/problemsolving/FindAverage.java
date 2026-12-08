package problemsolving;

public class FindAverage {
	public static void main(String[]args) {
		int numbers[]= {12,32,56,67,12,34,45};
		int sum=0;
		double average ;
		for(int i=0;i<numbers.length;i++) {
			sum= sum+numbers[i];
		}
		
		average=sum/numbers.length;
		System.out.println("Sum of the all the value is "+sum);
		System.out.println("Avg value is "+average);
	}

}
