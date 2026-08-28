import java.util.Scanner;

class BankAccount {
    private int accNo;
    private String name;
    private double balance;
    private static int count = 0;

    BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
        count++;
    }

    void deposit(double amt) {
        if (amt > 0) balance += amt;
    }

    void withdraw(double amt) {
        if (amt <= balance) balance -= amt;
    }

    double getBalance() {
        return balance;
    }

    void display() {
        System.out.println("Account Number: " + accNo);
        System.out.println("Account Holder: " + name);
        System.out.printf("Balance: ₹%.2f\n", balance);
    }

    static int getCount() {
        return count;
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int accNo = sc.nextInt();
        String name = sc.next();
        double bal = sc.nextDouble();
        BankAccount b = new BankAccount(accNo, name, bal);
        double dep = sc.nextDouble();
        b.deposit(dep);
        double wd = sc.nextDouble();
        b.withdraw(wd);
        b.display();
        System.out.println("Total Accounts: " + BankAccount.getCount());
    }
}
