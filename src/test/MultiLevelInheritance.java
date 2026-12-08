package test;

class Animal{
	void eat() {
		System.out.println("Dog is eating");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog is barking");
	}
}
class puppy extends Dog{
	void weep() {
		System.out.println("puppy is weeping .");
	}
}
public class MultiLevelInheritance {
	
	public static void main(String[]args) {
		puppy py = new puppy();
		py.eat();
		py.bark();
		py.weep();
}

}
