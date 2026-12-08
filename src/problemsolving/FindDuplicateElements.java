package problemsolving;

public class FindDuplicateElements {
	public static void main(String[]args) {
		int arr[]= {1,90,87,1,45,76,566,90};
		System.out.println("Duplicate Elements are :");
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.println(arr[i]);
				}
			}
		}
	}

}
