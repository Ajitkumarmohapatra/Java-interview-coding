package stringproblemsolving;

public class CountWords {
	public static void main(String[]args) {
		String str ="I love Automation testing ";
		String words[]=str.split("\\s+");
		System.out.println("Total words :"+words.length);
	}

}
