package problemsolving;

public class PrintMaxValue {
	public static void main(String[] args) {
		int number[]= {	5,10,56,2,89,34,892};
		int max=number[0];
		for(int i=1;i<=number.length-1;i++) {
			
			if(number[i]>max) {
				max=number[i];
			}
		}
		System.out.println(max);
	}

}
