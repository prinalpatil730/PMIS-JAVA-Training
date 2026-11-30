
// Parent class
class Bank {
    String accountHolder;

    Bank(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    void displayDetails() {
        System.out.println("Account Holder: " + accountHolder);
    }
}

// Child class
class SavingsAccount extends Bank {

    double interestRate = 4.5;
    double balance;

    SavingsAccount(String accountHolder, double balance) {
        super(accountHolder);
        this.balance = balance;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Account Type: Savings Account");
        System.out.println("Balance: Rs. " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
    }

    void calculateInterest() {
        double interest = balance * interestRate / 100;
        System.out.println("Yearly Interest: Rs. " + interest);
    }
}

// Main class
public class code {

    public static void main(String[] args) {

        SavingsAccount acc = new SavingsAccount("Prinal", 50000);

        System.out.println("----- Bank Account Details -----");
        acc.displayDetails();

        System.out.println("\n----- Interest Calculation -----");
        acc.calculateInterest();
    }
}
