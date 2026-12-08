package problemsolving;

public class CountTheTotalOddAndEvenNumber {
	public static void main(String[]args) {
		int arr[]= {2,4,5,6,7,9,11,13,14,15,16,17,18};
		int oddNumber[]=new int[8];
		int k=0;
		int evenNumber[]=new int[8];
		int j=0;
		
		System.out.println("The Even number is :");
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i] % 2==0) {
			//	System.out.println("Even Number"+arr[i]);
				evenNumber[j]=arr[i];
				System.out.println("Even Number"+evenNumber[j]);
				j++;
				
				
			}else {
			//	System.out.println("The Odd number is :"+arr[i]);
				oddNumber[k]=arr[i];
				System.out.println("odd Number"+oddNumber[k]);
				k++;
				
			}
		}
	}

}
