package stringproblemsolving;

public class CountVowelsConsonants {
	public static void main(String[]args) {
		String str="Automation";
		int vowels=0;
		int consonants=0;
		str=str.toLowerCase();
		for(int i=0;i<str.length();i++) {
			char ch =str.charAt(i);
			if(ch >='a'&& ch<='z') {
				if(ch =='a'||ch =='e'||ch =='i'|| ch=='o'||ch =='u') {
					vowels++;
				}else {
					consonants++;
				}
			}
		}
		System.out.println("No of vowels are :"+vowels);
		System.out.println("no of consonants are "+consonants);
	}

}
