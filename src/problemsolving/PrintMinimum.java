package problemsolving;

public class PrintMinimum {
	public static void main(String[] args) {
		int numbers[]= {23,89,34,56,2,56};
		int min=numbers[0];
		for(int i=1;i<numbers.length-1;i++) {
			if(min>numbers[i]) {
				min=numbers[i];
			}
		}
		System.out.println(min);
	}

}
