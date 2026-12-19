import java.util.Scanner;

class BankAccount {
    String accountNumber;
    int balance;

    public BankAccount(String accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}

public class Task05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int initialBalance = sc.nextInt();
        BankAccount account = new BankAccount("ACC-001", initialBalance);

        while (sc.hasNext()) {
            String op = sc.next();
            if (!sc.hasNextInt()) break;
            int amount = sc.nextInt();

            if (op.equalsIgnoreCase("deposit")) {
                account.deposit(amount);
            } else if (op.equalsIgnoreCase("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.balance);
        sc.close();
    }
}