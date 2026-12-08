package test;
class Test{
	int i; // instant variable 
	
	void setValue(int i) {
		this.i=i;
	}
	void show() {
		System.out.println(i);
	}
}
public class usingThisKeyword {
	public static void main(String[]args) {
		Test t = new Test();
		t.setValue(10);
		t.show();
	}

}
