package bank;

public class CheckingAccount extends BankAccount {
    public CheckingAccount(int balance) {
        super(balance);
    }
    public void withdraw(double amount) {
        if (amount<=0||amount > balance) {
            System.out.println("CheckingAccount:Insufficient Balance");
        }
        else {
            balance -=amount;
            System.out.println("CheckingAccount: Withdraw amount: "+amount+" New balance in now: "+balance);

        }
    }
    @Override
    public void deposit(double amount) {
        if(amount <=0){
            System.out.println("SavingAccount deposit is negative.Please Try Again");
        }
        else {
            balance += amount;
            System.out.println("SavingAccount Deposit: "+amount+" New balance is now: "+balance);
        }

    }
}
