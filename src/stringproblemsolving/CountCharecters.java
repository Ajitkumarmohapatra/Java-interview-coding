package stringproblemsolving;

public class CountCharecters {
	public static void main(String[]args) {
		String sentence="Learn new Technology";
		int lenth=sentence.length();
		System.out.println(lenth);
		
		//if you want to print only charecters excluding spaces 
		String withoutSpace=sentence.replace(" ", "");
		System.out.println(withoutSpace);
		int lenth1=withoutSpace.length();
		System.out.println("charecters without spaces are :"+lenth1);
	}
}
