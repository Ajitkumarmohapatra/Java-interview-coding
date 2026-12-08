package stringproblemsolving;

import java.util.Arrays;

public class Angram {
	public static void main(String[]args) {
		String str1="listeN";
		String str2="Silent";
		
		str1=str1.toLowerCase();
		str2=str2.toLowerCase();
		if(str1.length() !=str2.length()) {
			System.out.println("Not Angram");
		}
		char[] arr1=str1.toCharArray();
		char[] arr2=str2.toCharArray();
		
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		if(Arrays.equals(arr1, arr2)) {
			System.out.println("Anagram");
		}else {
			System.out.println("Not Angaram");
		}
	}

}
