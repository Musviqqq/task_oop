import exception.InvalidBalanceException;

public class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InvalidBalanceException {
        if (amount < 0|| amount > balance) {
            throw new InvalidBalanceException("Invalid amount");
        }
        balance -= amount;
        System.out.print("Withdraw Successful,New balance : " + balance);
    }

    public double getBalance() {
        return balance;
    }
}
