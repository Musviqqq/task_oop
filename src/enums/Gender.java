package enums;

public enum Gender {
    MALE,
    FEMALE;

    public static Gender of(String literal){
        Gender gender;
        switch (literal) {
            case "m","MALE"-> gender = Gender.MALE;
            case "f","FEMALE"-> gender = Gender.FEMALE;
            default -> throw new RuntimeException("Invalid gender, please enter 'm' or 'f'");
        }
        return gender;
    }

    public static Gender of(char literal){
        return Gender.of(String.valueOf(literal));
    }
}
