package task2;

public class Employee extends Person{
    private double salary;

    public Employee( String name,int age, double salary) {
        super(name, age);
        this.salary = salary;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Person{" + "name=" + super.getName() + ", age=" + super.getAge() + ", salary=" + salary + '}';
    }
}
