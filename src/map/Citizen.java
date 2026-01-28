package map;

import enums.Gender;

import java.io.Serializable;

public class Citizen implements Serializable {
    private final String fin;
    private final String name;
    private Integer age;
    private final Gender gender;


    public Citizen(String fin, String name, Integer age, Gender gender) {
        this.fin = fin;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    public String getFin() {
        return fin;
    }

    public String getName() {
        return name;
    }

    public Gender getGender() {
        return gender;
    }
    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Citizen{" +
                "fin='" + fin + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                '}';
    }

    public String formattedCitizen(){
        return new StringBuilder()
                .append("Citizen{")
                .append("fin='").append(fin).append(",")
                .append("name='").append(name).append(",")
                .append("age=").append(age).append(",")
                .append("gender=").append(gender).append("}")
                .toString();
    }

    public static Citizen of(String formattedLine){
        String[] line= formattedLine.split(",");
        return new Citizen(line[0],
                line[1],
                Integer.parseInt(line[2]),
                Gender.valueOf(line[3]));
    }
}
