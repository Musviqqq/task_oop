import exception.InvalidAgeException;

import java.sql.SQLException;
import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;

public class ExceptionsTasks {

    public static final Scanner sc = new Scanner(System.in);
    public static void divideByZero(){
        System.out.print("Enter the first number:");
        int a = sc.nextInt();
        System.out.print("Enter the second number:");
         int b = sc.nextInt();
        try{
            System.out.println(a/b);
        }
        catch(ArithmeticException e){
            System.out.println("Exception message: "+e.getMessage());
        }
    }

    public static void arraysOutOfRange(){
        try{
            int[] arr= {1,2,3,4,5};
            System.out.println(arr[10]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Exception message: "+e.getMessage());
        }
    }

    public static void numberFormat(){
        System.out.print("Enter the write for converting:");
        String input=sc.nextLine();

        try{
            int number=Integer.parseInt(input);
            System.out.println("You entered: "+number);

        }
        catch(NumberFormatException e){
            System.out.println("Exception message: "+e.getMessage());
        }
    }
    public static void singleCatctBlock(){

        try{
            String str=null;
            System.out.println(str.length());

            Object obj=Integer.valueOf(2);
            System.out.println((String) obj);

            int a = 10;
            int b = 0;
            int result = a / b;
        }
        catch(NullPointerException|ClassCastException e){
            System.out.println("An error occurred."+e.getMessage());
        }
        finally{
            System.out.println("Program closed.");
        }
    }

    public static void multiCatctBlock(){
        try {
            int a = 10;
            int b = 0;
            int result = a % b;
            System.out.println("Result: " + result);


            String[] arr = new String[3];
            System.out.println(arr[0].length());

        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }
        catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }


    }

    public static void finallyBlockPractice(){
        int[] array={1,2,3};
        try{
            int index=5;
            System.out.println("Value of index:"+array[index]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }
        finally{
            System.out.println("Element of array:"+ Arrays.toString(array));
        }

    }

    public static void inputValidation(){
        System.out.print("Enter your age:");
        int age=sc.nextInt();
        if(age<0 || age>120){
            throw new RuntimeException("Invalid age");
        }
        else{
            System.out.println("You are "+age+" years old");
        }
    }

    public static void customException(){
        System.out.print("Enter your age:");
        int age = sc.nextInt();
        if(age<18){
            throw new InvalidAgeException("Invalid age");
        }
        else{
            System.out.println("You are "+age+" years old");
        }

    }

    public static void method1(){
        System.out.println("Method 2 called");
        try{
            method2();
        }
        catch(ClassNotFoundException e){
            System.out.println("Caught ClassNotFoundException: "+e.getMessage());
        }
    }
    public static void method2()throws ClassNotFoundException{
        System.out.println("Method3 called");
        method3();
    }
    public static void method3() throws ClassNotFoundException{

        Class.forName("javax.management.Notification1");
        System.out.println("Class loaded successfully");
    }


    public static void connectToDatabase(boolean connected) throws SQLException {
        if(!connected){
            throw new SQLException("Connection Failed!");
        }
        System.out.println("Connected to database successfully");
    }


    public static void exceptionLogging(){
        try{
            String[] arr = new String[3];
            System.out.println(arr[0].length());
        }
        catch(NullPointerException e){
            System.out.println("Message: "+e.getMessage());
            System.out.println("Cause:"+ e.getCause());
            System.out.println("Stack Trace:");
            e.printStackTrace();

        }
    }
}
