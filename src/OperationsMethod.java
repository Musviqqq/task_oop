import map.Citizen;
import map.CitizenOperations;

import java.sql.SQLOutput;
import java.util.Optional;
import java.util.Scanner;

public class OperationsMethod {
    private static final Scanner scanner = new Scanner(System.in);
    CitizenOperations citizenOperations = new CitizenOperations();
    public void fullOperations(){
        String showInfo = """
                What do you want to do?
               Press 1:Add new Citizen
               Press 2:Get Citizen by id
               Press 3:Get Citizens by name
               Press 4:Get all citizens
               Press 5:End operations
               \s""";

        System.out.println(showInfo);
        for (int i = 0; i < 100; i++) {
            int choice = scanner.nextInt();
            switch (choice) {
                case 1-> citizenOperations.addCitizen();
                case 2->{
                    System.out.print("Enter the fin of citizen to get: ");
                    String fin=scanner.nextLine().trim();
                    Optional<Citizen> citizen =citizenOperations.getCitizenById(fin);
                    citizen.ifPresent(System.out::println);
                    break;
                }
                case 3->{
                    System.out.print("Enter the name of citizen to get: ");
                    String name=scanner.nextLine().trim();
                    Optional<Citizen> citizen =citizenOperations.getCitizenByName(name);
                    citizen.ifPresent(citizen1 -> System.out.println(citizen1.toString()));
                    break;
                }

                case 4->citizenOperations.getAllCitizens();
                case 5->System.exit(0);
                default -> throw new RuntimeException("Unexpected value: " + choice);
            }
        }
    }
}
