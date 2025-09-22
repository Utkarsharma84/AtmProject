import java.util.*;

class ATM {
    private double balance;
    private int pin;
    private Queue<String> transactionHistory; // Queue for transaction logs

    // Constructor
    public ATM(int pin) {
        this.pin = pin;
        this.balance = 0.0;
        this.transactionHistory = new LinkedList<>();
    }

    // Authenticate PIN
    public boolean authenticate(int enteredPin) {
        return this.pin == enteredPin;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: ₹" + amount);
            System.out.println("✅ Deposit Successful! Current Balance: ₹" + balance);
        } else {
            System.out.println("❌ Invalid amount!");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: ₹" + amount);
            System.out.println("✅ Withdrawal Successful! Current Balance: ₹" + balance);
        } else {
            System.out.println("❌ Insufficient Balance or Invalid amount!");
        }
    }

    // Balance Check
    public void checkBalance() {
        System.out.println("💰 Current Balance: ₹" + balance);
    }

    // Transaction History
    public void showTransactions() {
        System.out.println("\n📜 Transaction History:");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String txn : transactionHistory) {
                System.out.println(txn);
            }
        }
    }
}

public class ATMApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM(1234); // PIN set as 1234

        System.out.print("Enter ATM PIN: ");
        int enteredPin = sc.nextInt();

        if (!atm.authenticate(enteredPin)) {
            System.out.println("❌ Incorrect PIN! Exiting...");
            return;
        }

        int choice;
        do {
            System.out.println("\n===== ATM Menu =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmt = sc.nextDouble();
                    atm.deposit(depositAmt);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmt = sc.nextDouble();
                    atm.withdraw(withdrawAmt);
                    break;

                case 3:
                    atm.checkBalance();
                    break;

                case 4:
                    atm.showTransactions();
                    break;

                case 5:
                    System.out.println("Exiting... Thank you for using ATM!");
                    break;

                default:
                    System.out.println("❌ Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
