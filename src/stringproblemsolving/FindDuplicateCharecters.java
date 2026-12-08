package stringproblemsolving;

public class FindDuplicateCharecters {
	public static void main(String[]args) {
		String name= "programming";
		for(int i=0;i<name.length();i++) {
			for(int j=i+1;j<name.length();j++) {
				if(name.charAt(i)==name.charAt(j)) {
					System.out.println(name.charAt(i));
					break;
				}
			}
		}
	}
}
