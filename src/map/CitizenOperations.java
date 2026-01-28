package map;

import enums.Gender;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;


public class CitizenOperations implements Serializable {

    public  final Map<String, Citizen> CITIZEN_MAP = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public void addCitizen() {

        System.out.print("Enter the fin: ");
        String fin= scanner.nextLine().trim();
        System.out.print("Enter the name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter the age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter the gender: ");
        char genderChar = scanner.nextLine().toLowerCase().trim().charAt(0);

        Gender gender=Gender.of(genderChar);

         var citizen=new Citizen(fin,name,age,gender);
        CITIZEN_MAP.putIfAbsent(fin,citizen);

        System.out.printf("Citizen with %s successfully added!%n", fin);
    }

    public Optional<Citizen> getCitizenById(String fin) {
        return Optional.ofNullable(CITIZEN_MAP.get(fin));
    }

    public Optional<Citizen> getCitizenByName(String name) {
        return CITIZEN_MAP.values().stream()
                .filter(citizen -> citizen.getName().equals(name))
                .findFirst();
    }

    public List<Citizen> getAllCitizens(){
        return new ArrayList<>(CITIZEN_MAP.values());
    }

    public void exportToFile(Map<String, Citizen> citizenMap,String filename) throws IOException {
       String url="src/"+filename;
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(url))) {

            for (Citizen citizen1 : getAllCitizens()) {
                bw.write(citizen1.formattedCitizen());
                bw.newLine();
            }

            System.out.printf("Citizens successfully exported from %s%n", filename);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public Map<String,Citizen> importToFile(String filename) throws IOException {
        Map<String,Citizen> citizenMap=new HashMap<>();
        try(BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                var citizen=Citizen.of(line);
                citizenMap.put(citizen.getFin(),citizen);
            }
            System.out.printf("Citizens successfully imported from %s%n", filename);        }
        return citizenMap;
    }

}
