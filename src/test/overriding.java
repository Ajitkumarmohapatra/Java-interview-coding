package test;
class payment {

    public void makepayment() {

        System.out.println("Processing payment.......");
    }
}
class CreditCard extends payment {

    public void makepayment() {

        System.out.println("Payment Done Using Credit Card");
    }
}
class UPI extends payment {

    public void makepayment() {

        System.out.println("Payment Done Using UPI");

        super.makepayment();  // if you want to run parent class method then use super 
    }
}
public class overriding {
    public static void main(String args[]) {

        payment p1 = new CreditCard();
        p1.makepayment();

        payment p2 = new UPI();
        p2.makepayment();
    }
}