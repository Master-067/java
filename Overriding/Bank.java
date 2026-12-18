package Overriding;
import java.io.IOException;

class BankAccount {

    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) throws IOException {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (amount <= balance) {
            balance -= amount;
        }
        else {
            System.out.println("Insufficient balance");
        }

        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    protected double withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (balance - amount >= 5000) {
            balance -= amount;
        }
        else {
            System.out.println("Withdrawal rejected: Minimum balance ₹5000 required");
        }

        return balance;
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) throws IOException {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (balance - amount >= -50000) {
            balance -= amount;
        }
        else {
            System.out.println("Withdrawal rejected: Overdraft limit exceeded");
        }

        return balance;
    }
}

// Senior Citizen Account
class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    protected double withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (balance - amount >= -2000) {
            balance -= amount;
        }
        else {
            System.out.println("Withdrawal rejected: Additional benefit exceeded");
        }

        return balance;
    }
}

public class Bank {
    public static void main(String[] args) throws IOException {

        BankAccount account;

        // Savings Account
        account = new SavingsAccount(101, 20000);

        System.out.println("Savings Account:");
        System.out.println("Remaining Balance: "
                           + account.withdraw(10000));

        // Current Account
        account = new CurrentAccount(102, 10000);

        System.out.println("\nCurrent Account:");
        System.out.println("Remaining Balance: "
                           + account.withdraw(30000));

        // Senior Citizen Account
        account = new SeniorCitizenAccount(103, 10000);

        System.out.println("\nSenior Citizen Account:");
        System.out.println("Remaining Balance: "
                           + account.withdraw(11000));
    }
}