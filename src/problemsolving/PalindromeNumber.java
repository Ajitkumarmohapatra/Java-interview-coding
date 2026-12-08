package problemsolving;

public class PalindromeNumber {
	public static void main(String[]args) {
		int number=120;
		int orginal=number;
		int revNumber=0;
		int sum;
		while(number >0) {
			sum=number%10;
			revNumber=revNumber*10+sum;
			number=number/10;
		}
		if(orginal==revNumber) {
			System.out.println("Numberis palindrome "+orginal);
		}else {
			System.out.println("number is not palindrome :"+orginal);
		}
	}
}
