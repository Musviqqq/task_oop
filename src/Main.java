import bank.*;
import student.*;
import zoo.*;
import shop.*;
import library.*;


public class Main {
    public static void main(String[] args) {

        Library library =new Library(5);
        Book b=new Book("Social commentary","Musviq",2025);
        Book b1=new Book("Dystopian/Political","Murad",2026);
        Book b2=new Book("Pride and Prejudice","Ali",2027);

        library.addBook(b);
        library.addBook(b1);
        library.addBook(b2);


        library.showAviableBooks();

        b1.borrow();
        library.showAviableBooks();

        b1.returnBook();
        library.showAviableBooks();






        Animal leon=new Leon();
        Animal elephant=new Elephant();
        Animal monkey=new Monkey();

        ((Leon) leon).makeSound();
        ((Elephant) elephant).makeSound();
        ((Monkey) monkey).makeSound();








        Product product=new Product("Mouse",200);
        Product product1=new Product("List",100);
        Product product2=new Product("Screen",300);
        Product product3=new Product("Button",200);

       ShoppingCard shoppingCard=new ShoppingCard(4);

        shoppingCard.addItem(product,2);
        shoppingCard.addItem(product1,1);
        shoppingCard.addItem(product2,3);
        shoppingCard.addItem(product3,4);

        shoppingCard.getTotalPrice();
        shoppingCard.showItems();

        System.out.println();
        shoppingCard.removeItem("Mouse");

        shoppingCard.showItems();








        BankAccount[] accounts = new BankAccount[10];
        accounts[0]=new SavingAccount(1000);
        accounts[1]=new CheckingAccount(2000);
        accounts[2]=new SavingAccount(3000);

        for (BankAccount account : accounts) {
            if (account != null) {
                account.deposit(500);
                account.withdraw(1800);
                System.out.println("Final Balance:" + account.getBalance());
                System.out.println("------------");
            }
        }









        Student student1 = new UndergraduateStudent("Ali",40);
        Student student2 = new GraduateStudent("Bob",90,10);


        System.out.println(student1.getName() + " final grade: " + student1.getFinalGrade());
        System.out.println(student2.getName() + " final grade: " + student2.getFinalGrade());


        System.out.println(student2.getFinalGrade());


    }
}
