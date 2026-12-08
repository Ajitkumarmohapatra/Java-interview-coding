package problemsolving;

public class RemoveDuplicateElements {
	public static void main(String[]args) {
		int numbers[]= {10,20,30,40,50,50,10,20};
		for(int i=0;i<numbers.length;i++) {
			
			boolean isDuplicate=false;
			
			for(int j=0;j<i;j++) {
				if(numbers[i]==numbers[j]) {
					
					isDuplicate=true;
					break;
				}
			}
			if(!isDuplicate) {
				System.out.print(numbers[i]+",");
			}
		}
	}
}
