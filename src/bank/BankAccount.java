package bank;

public abstract class BankAccount {
    protected double balance;
    public abstract  void withdraw(double amount);
    public abstract  void deposit(double amount);
    public BankAccount(double balance) {
        this.balance = balance;
    }
    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
