class NegativeBalanceException extends Exception {
    public NegativeBalanceException(String message) {
        super(message);
    }
}

class Account {
    private String accountType;
    private String accountNumber;
    private double balance;
    private double minimumBalance;

    public Account(String accountType, String accountNumber, double balance, double minimumBalance) {
        this.accountType = accountType;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.minimumBalance = minimumBalance;
    }

    public void calculateInterest(double rate, int time) throws NegativeBalanceException {
        if (balance < 0) {
            throw new NegativeBalanceException("Balance is negative. Cannot calculate interest.");
        }
        double interest = (balance * rate * time) / 100;
        System.out.println("Simple Interest calculated: " + interest);
    }

    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

class Customer {
    private String name;
    private String id;
    private String address;
    private String phoneNo;
    private Account account; // Association

    public Customer(String name, String id, String address, String phoneNo, Account account) {
        this.name = name;
        this.id = id;
        this.address = address;
        this.phoneNo = phoneNo;
        this.account = account;
    }

    public void disp() {
        System.out.println("--- Customer Details ---");
        System.out.println("Customer ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone Number: " + phoneNo);
        System.out.println("--- Account Details ---");
        account.displayAccountInfo();
        
        try {
            account.calculateInterest(5.0, 2); // Assume 5% rate and 2 years time for simple interest
        } catch (NegativeBalanceException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}

public class Q6_CustomerAccount {
    public static void main(String[] args) {
        // Test case 1: Positive balance
        Account acc1 = new Account("Savings", "ACC123456", 10000, 1000);
        Customer cust1 = new Customer("John Doe", "C001", "123 Main St", "555-1234", acc1);
        cust1.disp();
        
        System.out.println("\n-----------------------------------\n");
        
        // Test case 2: Negative balance
        Account acc2 = new Account("Current", "ACC987654", -500, 0);
        Customer cust2 = new Customer("Jane Smith", "C002", "456 Oak Ave", "555-5678", acc2);
        cust2.disp();
    }
}
