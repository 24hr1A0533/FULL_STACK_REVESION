package Day12;

class Account {
    int accountNumber;
    String holderName;
    double balance;

    Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: ₹" + balance);
    }
}

class SavingsAccount extends Account {

    SavingsAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    void displayDetails() {
        double interest = balance * 0.04;
        System.out.println("\n--- Savings Account ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: ₹" + balance);
        System.out.println("Interest: ₹" + interest);
    }
}

class CurrentAccount extends Account {

    CurrentAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    void displayDetails() {
        double serviceCharge = 500;
        System.out.println("\n--- Current Account ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: ₹" + balance);
        System.out.println("Service Charge: ₹" + serviceCharge);
    }
}

class FixedDepositAccount extends Account {

    FixedDepositAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    void displayDetails() {
        double interest = balance * 0.08;
        System.out.println("\n--- Fixed Deposit Account ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: ₹" + balance);
        System.out.println("Interest: ₹" + interest);
    }
}

public class D12T15 {
    public static void main(String[] args) {

        Account a1 = new SavingsAccount(101, "Kishu", 50000);
        Account a2 = new CurrentAccount(102, "Honey", 80000);
        Account a3 = new FixedDepositAccount(103, "Ravi", 100000);

        a1.displayDetails();
        a2.displayDetails();
        a3.displayDetails();
    }
}