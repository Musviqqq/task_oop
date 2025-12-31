import enums.ErrorMessages;
import exception.BankOperationException;
import exception.InvalidBalanceException;

import java.sql.SQLOutput;
import java.util.Scanner;
//Task 12----
public class BankOperations {

    private final String pin="1234";

    private Integer balance;

    private Integer dailyWithDraw=0;

    private final Integer DAILY_LIMIT=800;

    private final Scanner sc=new Scanner(System.in);

    public Integer getBalance() {
        return balance;
    }

    public void setBalance(Integer balance) {
        this.balance = balance;
    }
    public BankOperations(int balance) {
        this.balance = balance;
    }

    public void checkPin(){
        System.out.print("Enter your pin:");
        String inputPin=sc.nextLine();
        if(!pin.equals(inputPin)){
            throw new BankOperationException(ErrorMessages.INVALID_PIN.name(),ErrorMessages.INVALID_PIN.getMessage());
        }
        System.out.println("PIN IS VALID.");
    }

    public void withDraw(int amount) throws BankOperationException {

//        System.out.print("How much do you want to withdraw:");
//         int amount=sc.nextInt();
        if (amount < 0|| amount > balance) {
            throw new BankOperationException(ErrorMessages.INSUFFICIENT_BALANCE.name(),ErrorMessages.INSUFFICIENT_BALANCE.getMessage());
        }

        if(dailyWithDraw+amount>DAILY_LIMIT){
            throw new BankOperationException(ErrorMessages.DAILY_LIMIT_EXCEEDED.getMessage(), ErrorMessages.DAILY_LIMIT_EXCEEDED.getMessage());
        }
        balance -= amount;
        dailyWithDraw+=amount;
        System.out.println("Withdraw Successful,New balance : " + balance);
        System.out.println("How much is the limit: "+(DAILY_LIMIT-dailyWithDraw));


    }




}
