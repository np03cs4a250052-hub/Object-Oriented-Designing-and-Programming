
package Tutorial4;

import java.util.Scanner;

class LowBalanceException extends Exception {

    public LowBalanceException(String message) {
        super(message);
    }

}

class BankAccount {

    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws LowBalanceException {

        if (balance - amount < 1000) {
            throw new LowBalanceException("Withdrawal denied! Minimum balance must be 1000.");
        }

        balance = balance - amount;

        System.out.println("Withdrawal successful!");
        System.out.println("Remaining balance: " + balance);

    }

}

public class Task14 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount(5000);

        try {

            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();

            account.withdraw(amount);

        }

        catch (LowBalanceException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
