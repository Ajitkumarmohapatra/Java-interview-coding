package problemsolving;

public class Find2ndLargestNumber {
	public static void main(String[]args) {
		int numbers[]= {12,34,56,67,87,90,56,900,899};
		int temp;
		for(int i=0;i<numbers.length;i++) {
			for(int j=i+1;j<numbers.length;j++) {
				if(numbers[i]<numbers[j]) {
					temp=numbers[i];
					numbers[i]=numbers[j];
					numbers[j]=temp;
				}
			}
		}
		System.out.println("2nd largest number is "+numbers[1]);
	}

}
