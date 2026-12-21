
abstract class Account {
    final int accountNumber;
    final double minimumBalance = 1000;
    double balance;

    Account(int no, double balance) {
        accountNumber = no;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
    }

    abstract void withdraw(double amount);

    void display() {
        System.out.println("Account: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account {
    SavingsAccount(int no, double balance) {
        super(no, balance);
    }

    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Savings Withdrawal Successful");
        } else {
            System.out.println("Minimum Balance Required");
        }
    }
}

class CurrentAccount extends Account {
    CurrentAccount(int no, double balance) {
        super(no, balance);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Current Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        Account a1 = new SavingsAccount(101, 5000);
        Account a2 = new CurrentAccount(102, 5000);

        a1.deposit(1000);
        a1.withdraw(2000);
        a1.display();

        a2.withdraw(3000);
        a2.display();
    }
}
