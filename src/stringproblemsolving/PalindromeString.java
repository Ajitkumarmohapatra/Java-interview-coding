package stringproblemsolving;

public class PalindromeString {
	public static void main(String[]args) {
		String name= "mam";  // it is palindrome string or not 
		String reverse="";
		for(int i=name.length()-1;i>=0;i--) {
			reverse=reverse+name.charAt(i);
		}
		System.out.println("Orginal String :"+name);
		System.out.println("Reverse String :"+reverse);
		
		if(name.equals(reverse)) {
			System.out.println(name+": is palindrome String");
		}else {
			System.out.println(name+": is not palindrome string");
		}
	}

}
