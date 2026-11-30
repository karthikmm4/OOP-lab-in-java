
package transaction;

public class Account {

    int accountNumber;
    double balance;

    public Account(int number, double amount) {
        accountNumber = number;
        balance = amount;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited: Rs." + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn: Rs." + amount);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}
