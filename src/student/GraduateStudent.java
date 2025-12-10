package student;

public class GraduateStudent extends Student {
    protected int bonus;
    public GraduateStudent(String name, int grade,int bonus) {
        super(name, grade);
        this.bonus = bonus;
    }



    @Override
    public int getFinalGrade() {
        return grade+bonus;
    }
}
