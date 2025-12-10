package bank;

public class SavingAccount extends BankAccount {
    //Withdraw is limited:1000$

    public SavingAccount(double balance) {
        super(balance);
    }
    @Override
    public void withdraw(double amount) {
        if(amount < 0 || amount > 1000){
            System.out.println("Balance is out of range,limit:1000");
            return;
        }
        if(amount<=balance){
            balance -= amount;
            System.out.println("SavingAccount Withdraw: "+amount+" New balance is now: "+balance);

        }
        else {
            System.out.println("SavingAccount:Insufficient Balance");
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
