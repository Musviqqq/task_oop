package task5;

public class Developer extends Employee {
    public Developer(String name,double salary,double bonus){
        super(name,salary,bonus);
    }
    @Override
    public double calculateSalary() {
        return getSalary()+getBonus();
    }
}
