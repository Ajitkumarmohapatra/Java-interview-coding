package problemsolving;

public class ReverseString {
	public static void main(String[] args) {
		String name="Ajit"; //tijA
		String rev="";
		int length=name.length();
		for(int i=length-1;i>=0;i--) {
			rev=rev+name.charAt(i);
		}
		System.out.println("the reverse of the number is : "+rev);
		
	}

}
