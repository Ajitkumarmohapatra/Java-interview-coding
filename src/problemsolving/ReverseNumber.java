package problemsolving;

public class ReverseNumber {
	public static void main(String[] args) {
		int number=123; //321
		int reverseNumber=0;
		int sum;
		while(number>0) {
			sum=number %10;
			reverseNumber=reverseNumber*10+sum;
			number=number/10;
			
		}
		System.out.println(reverseNumber);
	}

}
