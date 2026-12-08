package problemsolving;

public class FindMissingNumber {
	public static void main(String[]args) {
		int numbers[]= {1,2,3,4,6};
		int actualSum=0;
		for(int i =0;i<numbers.length;i++) {
			actualSum=actualSum+numbers[i];
		}
			int n=6;
			 int expectedSum= n*(n+1)/2;
			 int missingNumber=expectedSum-actualSum;
			 System.out.println("Expected sum :"+expectedSum);
			 System.out.println("Actual Sum:"+actualSum);
			 System.out.println("Missing Number"+missingNumber);
		
	}

}
