import java.util.*;

interface PaymentMethod {
    void pay(double amt);
    void refund(double amt);
}

class CreditCardPayment implements PaymentMethod {
    public void pay(double amt) { System.out.println("Credit Card Payment of ₹" + amt + " Successful"); }
    public void refund(double amt) { System.out.println("Credit Card Refund of ₹" + amt + " Successful"); }
}

class UPIPayment implements PaymentMethod {
    String id;
    UPIPayment(String id) { this.id = id; }
    public void pay(double amt) { System.out.println("UPI Payment of ₹" + amt + " Successful"); }
    public void refund(double amt) { System.out.println("UPI Refund of ₹" + amt + " Successful"); }
}

class WalletPayment implements PaymentMethod {
    public void pay(double amt) { System.out.println("Wallet Payment of ₹" + amt + " Successful"); }
    public void refund(double amt) { System.out.println("Wallet Refund of ₹" + amt + " Successful"); }
}

class PaymentProcessor {
    PaymentMethod pm;
    PaymentProcessor(PaymentMethod pm) { this.pm = pm; }
    void processPay(double amt) { pm.pay(amt); }
    void processRefund(double amt) { pm.refund(amt); }
}

public class PaymentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String method = sc.next();
        double amt = sc.nextDouble();
        if (method.equals("UPI")) {
            String id = sc.next();
            PaymentProcessor p = new PaymentProcessor(new UPIPayment(id));
            p.processPay(amt);
        } else if (method.equals("Card")) {
            PaymentProcessor p = new PaymentProcessor(new CreditCardPayment());
            p.processPay(amt);
        } else {
            PaymentProcessor p = new PaymentProcessor(new WalletPayment());
            p.processPay(amt);
        }
    }
}
