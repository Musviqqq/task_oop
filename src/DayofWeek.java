public enum DayofWeek {
    MONDAY(1),
    TUESDAY(2),
    WEDNESDAY(3),
    THURSDAY(4),
    FRIDAY(5),
    SATURDAY(6),
    SUNDAY(7);

    private final int value;

    DayofWeek(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }


    public static void printDayType(DayofWeek dayofWeek) {
        switch (dayofWeek) {
            case MONDAY, TUESDAY, WEDNESDAY,THURSDAY,FRIDAY -> System.out.println(dayofWeek+" is a Weekday");
            case SATURDAY,SUNDAY ->  System.out.println(dayofWeek+" is a Weekend");
            default -> System.out.println(dayofWeek+" is NOT a correct");
        }
    }

}
