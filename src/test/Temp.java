package test;
class tx{
	
	int a = 10;
	void show() {
		
		System.out.println("show method is running ...........");
	}
}
public class Temp {
	public static void main(String[] args) {
		tx x = new tx();
		System.out.println(x.a);
		x.show();
	}
}
