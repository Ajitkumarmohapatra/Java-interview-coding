package stringproblemsolving;



public class RemoveSpace {
	public static void main(String[]args) {
		String name="Mummy  daddy   ";
		String result="";
		for(int i=0;i<name.length();i++) {
			if(name.charAt(i)!=' '){
				result= result+name.charAt(i);
			}
		}
		System.out.println("orginal String "+name);
		System.out.println("Modified string "+result);
		
	}

}
