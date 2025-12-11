package task5;

public class Manager extends Employee{

    public Manager(String name,double salary,double bonus){
        super(name,salary,bonus);
    }
    @Override
    public double calculateSalary() {
        return getSalary()+2*getBonus();
    }
}
