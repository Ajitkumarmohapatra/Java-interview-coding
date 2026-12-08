package test;

class employeex{
	private double balance;
	
	public void deposit(double amount) {
		if(amount >0) {
			balance=balance+amount;
			System.out.println("The deposited amount is "+amount);
		}else {
			System.out.println("invalid , the deposiit amount is not success");
		}
	}
	public void withdraw(double amount) {
		if(amount >0 && amount < balance) {
			balance= balance-amount;
			System.out.println("Amount withdrawl"+amount);
		}else {
			System.out.println("something went wrong please try again ");
		}
	}
	public double getBalance() {
		return balance;
	}
	}

public class exxxmp {
	public static void main(String []args) {
		employeex e1 =new employeex();
		e1.deposit(1250.21);
		e1.withdraw(1251.91);
		System.out.println("current acount balance is "+e1.getBalance());
		
	}

}
