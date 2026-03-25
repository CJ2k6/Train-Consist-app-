import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Train Conist Management App");
        List<String> trainConsist = new ArrayList<>();
        System.out.println("Train Boogies :" + trainConsist.size());
        System.out.println("Current Train consist " + trainConsist);
        trainConsist.add("Sleeper");trainConsist.add("Ac Chair");trainConsist.add("First Class");
        System.out.println("After adding Boogies");System.out.println("Passenger Boogies "+trainConsist);
        trainConsist.remove("Ac Chair ");trainConsist.remove("Passenger Boogies after removing Ac Chair "+trainConsist);
        System.out.println("Checking if 'Sleeper' Exisits ");System.out.println("Contains Sleeper?? "+trainConsist.contains("Sleeper"));



    }

}