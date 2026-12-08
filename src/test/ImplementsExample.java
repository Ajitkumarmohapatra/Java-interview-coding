package test;
interface A{
	void print();
}
interface B{
	void show();
}

public class ImplementsExample implements A,B{
	public void print() {
		System.out.println("A class is running .");
	}
	public void show() {
		System.out.println("B class is running .");
	}
	public static void main (String []args) {
		
		ImplementsExample ie= new ImplementsExample();
		ie.print();
		ie.show();
	}

}
