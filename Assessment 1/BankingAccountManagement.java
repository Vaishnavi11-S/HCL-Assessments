import java.util.Scanner;
import java.util.Locale;

class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    double calculateFinalBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;

    SavingsAccount(int accountNumber, double balance,
                   double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    double calculateFinalBalance() {
        return balance + (balance * interestRate / 100);
    }
}

class CurrentAccount extends BankAccount {
    double overdraftLimit;

    CurrentAccount(int accountNumber, double balance,
                   double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    double calculateFinalBalance() {
        return balance + overdraftLimit;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int accountType = sc.nextInt();
        int accountNumber = sc.nextInt();
        double balance = sc.nextDouble();
        double value = sc.nextDouble();

        BankAccount account;

        if (accountType == 1) {
            account = new SavingsAccount(
                accountNumber, balance, value
            );
        } else {
            account = new CurrentAccount(
                accountNumber, balance, value
            );
        }

        System.out.printf(
            Locale.US, "%.2f%n",
            account.calculateFinalBalance()
        );

        sc.close();
    }
}
