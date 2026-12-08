package methods;
class BaseTest {
    void openBrowser() {
        System.out.println("Opening Chrome browser"); // default
    }
}
public class test {
	public static void main(String []args) {
		BaseTest bt = new BaseTest();
		bt.openBrowser();
	}
}
