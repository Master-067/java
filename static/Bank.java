class BankAccount {
    int accountNumber;
    double balance;
    static double interestRate = 6.0;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void setInterestRate(double newRate) {
        interestRate = newRate;
    }

    static double calculateInterest(BankAccount account) {
        return (account.balance * interestRate) / 100;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest(this));
        System.out.println();
    }
}

public class Bank {
    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);

        System.out.println("Initial Interest Rate: "+ BankAccount.interestRate + "%");

        a1.display();
        a2.display();

        BankAccount.setInterestRate(8.0);

        System.out.println("Updated Interest Rate: " + BankAccount.interestRate + "%");

        a1.display();
        a2.display();
    }
}
