package student;

public class UndergraduateStudent extends Student {

    public UndergraduateStudent(String name, int grade) {
        super(name,grade);
        System.out.print("Undergraduate Student final grade:");
    }

    @Override
    public int getFinalGrade() {
            return grade;
        }

}
