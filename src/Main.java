
import enums.Gender;
import map.Citizen;
import map.CitizenOperations;

import java.io.*;
import java.nio.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.lang.*;


public class Main {
    public static void main(String[] args) throws IOException {

        CitizenOperations citizenOperations = new CitizenOperations();

        citizenOperations.addCitizen();
        Citizen citizen=new Citizen("1","MKk",22, Gender.MALE);


        String xml= """
                <?xml version="1.0"?>
                <fin>%s</fin>
                <name>%s</name>
                <age>%s</age>
                <gender>%s</gender>
                """.formatted(citizen.getFin(),citizen.getName(),citizen.getAge(),citizen.getGender());
        ObjectOutputStream oos= new ObjectOutputStream(new FileOutputStream("tasks.xml"));
        oos.writeObject(citizenOperations);
        oos.writeObject(xml.getBytes(StandardCharsets.UTF_8));


        ObjectInputStream ois= null;
        try {
            ois = new ObjectInputStream(new FileInputStream("tasks.xml"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        ois.readAllBytes();
        ois.close();

        ClassLoader classLoader = Main.class.getClassLoader();
        System.out.println(classLoader.getResource("tasks.xml"));
    }
}
