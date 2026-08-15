class BankAccount {
    private int accno;
    private String accType;
    private double balance;
    private static double interestRate;

    // Static block to initialize the static variable
    static {
        interestRate = 4.5;
        System.out.println("Static block executed. Interest rate initialized to " + interestRate + "%");
    }

    public BankAccount(int accno, String accType, double balance) {
        this.accno = accno;
        this.accType = accType;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount + ". New Balance: $" + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount + ". New Balance: $" + balance);
        } else {
            System.out.println("Insufficient funds or invalid withdrawal amount.");
        }
    }

    public void displayDetails() {
        System.out.println("Account No: " + accno + ", Type: " + accType + ", Balance: $" + balance + ", Interest Rate: " + interestRate + "%");
    }
}

public class Q5_BankApp {
    public static void main(String[] args) {
        System.out.println("Creating first account:");
        BankAccount acc1 = new BankAccount(1001, "Savings", 5000);
        acc1.displayDetails();
        
        System.out.println("\nPerforming transactions:");
        acc1.deposit(2000);
        acc1.withdraw(1500);
        acc1.withdraw(10000); // Should show insufficient funds
        
        System.out.println("\nFinal details:");
        acc1.displayDetails();
    }
}
