import java.util.Scanner;

interface BankAccount {
    void deposit(double amount);
    void withdraw(double amount);
    void displayBalance();
}

class SavingsAccount implements BankAccount {
    double balance = 0;

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited in Savings Account");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn from Savings Account");
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void displayBalance() {
        System.out.println("Savings Account Balance: " + balance);
    }
}

class CurrentAccount implements BankAccount {
    double balance = 0;

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited in Current Account");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn from Current Account");
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void displayBalance() {
        System.out.println("Current Account Balance: " + balance);
    }
}

public class bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SavingsAccount savings = new SavingsAccount();
        CurrentAccount current = new CurrentAccount();

        System.out.print("Enter deposit amount for Savings Account: ");
        savings.deposit(sc.nextDouble());
        savings.displayBalance();

        System.out.print("Enter withdrawal amount from Savings Account: ");
        savings.withdraw(sc.nextDouble());
        savings.displayBalance();

        System.out.print("\nEnter deposit amount for Current Account: ");
        current.deposit(sc.nextDouble());
        current.displayBalance();

        System.out.print("Enter withdrawal amount from Current Account: ");
        current.withdraw(sc.nextDouble());
        current.displayBalance();

        sc.close();
    }
}