package problemsolving;

public class PrintArray {
	public static void main(String[] args) {
		String data[]= {"Ajit","Prathamesh","Chiks","uuu","hhh"};
		for(int i=0;i<=data.length-1;i++) {
			System.out.println(data[i]);
		}
		System.out.println("using for each loop....");
		for(String tv:data) {
			System.out.println(tv);
		}
	}

}
