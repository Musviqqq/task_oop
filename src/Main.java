import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Calculator add=(a,b)-> a+b;
        Calculator multiply=(a,b)->a*b;
        System.out.println(add.operate(5,5));
        System.out.println(multiply.operate(5,5));


        DayofWeek.printDayType(DayofWeek.MONDAY);
        DayofWeek.printDayType(DayofWeek.SATURDAY);



        TrafficLight.printAction(TrafficLight.RED);
        TrafficLight.printAction(TrafficLight.YELLOW);
        TrafficLight.printAction(TrafficLight.GREEN);


    }
}
