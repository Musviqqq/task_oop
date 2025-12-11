import task1.*;
import task2.*;
import task3.*;
import task4.*;
import task5.Developer;
import task5.Employee;
import task5.Manager;

public class Main {
    public static void main(String[] args) {

        Animal dog = new Dog();
        Animal cat = new Cat();
        dog.sound();
        cat.sound();


        Person person=new task2.Employee("Ali",21,2000.0);
        System.out.println(person);




        Shape s1 = new Circle(5);
        Shape s2 = new Square(4);

        System.out.println("Circle area: " + s1.area());
        System.out.println("Square area: " + s2.area());




         ElectricCar car = new ElectricCar();
         car.start();
         car.drive();
         car.batteryCharger();




         Employee employee1 = new Manager("Ali",2000,200);
         Employee employee2 = new Developer("Murad",1000,100);

        System.out.println("Final salary for manager:"+employee1.calculateSalary());
        System.out.println("Final salary for developer:"+employee2.calculateSalary());

    }
}
