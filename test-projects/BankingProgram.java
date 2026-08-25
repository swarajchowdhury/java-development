import java.util.Scanner;

public class BankingProgram {
    static String[] names = new String[100];
    static int[] accNos = new int[100];
    static double[] balances = new double[100];
    static int count = 0;

    static void createAccount(String name, int accNo, double balance) {
        names[count] = name;
        accNos[count] = accNo;
        balances[count] = balance;
        count++;
        System.out.println("Account created successfully.");
    }

    static int findAccount(int accNo) {
        for (int i = 0; i < count; i++) {
            if (accNos[i] == accNo) return i;
        }
        return -1;
    }

    static void deposit(int accNo, double amount) {
        int idx = findAccount(accNo);
        if (idx != -1 && amount > 0) {
            balances[idx] += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid account or amount.");
        }
    }

    static void withdraw(int accNo, double amount) {
        int idx = findAccount(accNo);
        if (idx != -1 && amount > 0 && balances[idx] >= amount) {
            balances[idx] -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid account or insufficient balance.");
        }
    }

    static void checkBalance(int accNo) {
        int idx = findAccount(accNo);
        if (idx != -1) {
            System.out.println("Account Holder: " + names[idx]);
            System.out.println("Account Number: " + accNos[idx]);
            System.out.println("Balance: " + balances[idx]);
        } else {
            System.out.println("Account not found.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    sc.nextLine(); 
                    String name = sc.nextLine();
                    System.out.print("Enter account number: ");
                    int accNo = sc.nextInt();
                    System.out.print("Enter initial balance: ");
                    double bal = sc.nextDouble();
                    createAccount(name, accNo, bal);
                    break;
                case 2:
                    System.out.print("Enter account number: ");
                    accNo = sc.nextInt();
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    deposit(accNo, dep);
                    break;
                case 3:
                    System.out.print("Enter account number: ");
                    accNo = sc.nextInt();
                    System.out.print("Enter withdrawal amount: ");
                    double wd = sc.nextDouble();
                    withdraw(accNo, wd);
                    break;
                case 4:
                    System.out.print("Enter account number: ");
                    accNo = sc.nextInt();
                    checkBalance(accNo);
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);

        sc.close();
    }
}
