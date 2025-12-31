import exception.BankOperationException;
import exception.InvalidAgeException;
import exception.InvalidBalanceException;

import java.sql.SQLException;
import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

       // Task1
       ExceptionsTasks.divideByZero();

        // Task2
        ExceptionsTasks.arraysOutOfRange();

        // Task3
        ExceptionsTasks.numberFormat();

        // Task4
        ExceptionsTasks.singleCatctBlock();

        // Task5
        ExceptionsTasks.multiCatctBlock();

        // Task6
        ExceptionsTasks.finallyBlockPractice();

        // Task7
        ExceptionsTasks.inputValidation();


        // Task8
        ExceptionsTasks.customException();


        // Task9
        ExceptionsTasks.method1();

        // Task10
        try {
            ExceptionsTasks.connectToDatabase(false);
        }
        catch (SQLException e){
            System.out.print("Exception handled in main: " +e.getMessage());
        }


        // Task11
        BankAccount bankAccount=new BankAccount(1000);
        try {
            bankAccount.withdraw(1500);
        }
        catch (InvalidBalanceException e) {
            System.out.println("Exception occured:"+e.getMessage());
        }


        // Task12
        BankOperations bank=new BankOperations(1000);
        try{
            bank.checkPin();
            bank.withDraw(100);
            bank.withDraw(500);
            bank.withDraw(400);
        }
        catch (BankOperationException e){
            System.err.println(e.code);

        }



        // Task13
        ExceptionsTasks.exceptionLogging();


    }
}
