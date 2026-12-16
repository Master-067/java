class BankAccount {
    protected String accountNo;
    protected String holderName;
    protected double balance;

    BankAccount(String accountNo, String holderName, double balance) {
        this.accountNo = accountNo;
        this.holderName = holderName;
        this.balance = balance;
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;
    private double minBalance;

    SavingsAccount(BankAccount acc,
                   double interestRate,
                   double minBalance) {

        super(acc.accountNo, acc.holderName, acc.balance);
        this.interestRate = interestRate;
        this.minBalance = minBalance;
    }

    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Withdrawal rejected");
        }
    }

    void addInterest() {
        balance += balance * interestRate / 100;
    }

    void display() {
        System.out.println("Balance: " + balance);
    }
}

public class Account {
    public static void main(String[] args) {

        BankAccount acc =
                new BankAccount("A101", "Harry", 10000);

        SavingsAccount s =
                new SavingsAccount(acc, 5, 3000);

        s.withdraw(2000);  // success
        s.withdraw(6000);  // rejected

        s.addInterest();
        s.display();
    }
}