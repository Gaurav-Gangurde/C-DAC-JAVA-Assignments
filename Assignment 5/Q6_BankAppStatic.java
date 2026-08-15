class BankAccountStatic {
    private int accno;
    private String accType;
    private double balance;
    private static double interestRate = 4.5;

    public BankAccountStatic(int accno, String accType, double balance) {
        this.accno = accno;
        this.accType = accType;
        this.balance = balance;
    }

    // Static method to calculate interest
    public static double calculateInterest(double balance, double rate) {
        return (balance * rate) / 100;
    }

    public void displayDetails() {
        double interestEarned = calculateInterest(this.balance, interestRate);
        System.out.println("Account No: " + accno);
        System.out.println("Account Type: " + accType);
        System.out.println("Current Balance: $" + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest Earned: $" + interestEarned);
        System.out.println("Total after interest: $" + (balance + interestEarned));
        System.out.println("---------------------------------");
    }
}

public class Q6_BankAppStatic {
    public static void main(String[] args) {
        BankAccountStatic acc1 = new BankAccountStatic(1002, "Current", 10000);
        BankAccountStatic acc2 = new BankAccountStatic(1003, "Savings", 25000);
        
        System.out.println("Account 1 Details:");
        acc1.displayDetails();
        
        System.out.println("Account 2 Details:");
        acc2.displayDetails();
    }
}
