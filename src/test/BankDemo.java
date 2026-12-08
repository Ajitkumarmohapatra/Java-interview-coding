package test;

class BankAccount {

    
    private double balance;

   
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }


    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    
    public double getBalance() {
        return balance;
    }
}

public class BankDemo {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        //  Direct access not allowed
        // account.balance = 10000;  // ERROR (because balance is private)

        //  Access through methods
        account.deposit(5000);
        account.withdraw(2000);

        System.out.println("Final Balance: " + account.getBalance());
    }
}
