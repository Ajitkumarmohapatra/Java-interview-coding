package collection;
class Employee4{
	private int empid;
	
	public void setempid(int empid) {
		this.empid=empid;
	}
	
	public int getempid() {
		return empid;
	}
}
public class Test12 {
	public static void main(String []args) {
		Employee4 ee= new Employee4();
		ee.setempid(230);
		System.out.println(ee.getempid());
	}
}
