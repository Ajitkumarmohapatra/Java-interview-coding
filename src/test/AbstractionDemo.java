package test;
abstract class vehcile{
	abstract void start();
}
class car2 extends vehcile{
	void start() {
		System.out.println("car starts with key use extends ");
	}
}
public class AbstractionDemo extends vehcile{
	void start() {
		System.out.println("scooter starts with kick");
	}
	public static void main(String []args) {
		car2 cr = new car2();
		cr.start();
		AbstractionDemo ac= new AbstractionDemo();
		ac.start();
	}
}
