package problemsolving;

public class FindDuplicateElementsInAnArray {
	public static void main(String[] args) {
		int data[]= {10,20,30,10,11,11,12,13,45,67,78,89,87,87,23,67,23};
		for(int i=0;i<data.length;i++) {
			for(int j=i+1;j<data.length;j++) {
				if(data[i]==data[j]) {
					System.out.println(data[i]);
				}
			}
		}
	}

}
