import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Train Conist Management App");
        Map<String,Integer> capacityMap= new HashMap<>();
        capacityMap.put("First Class",24);capacityMap.put("Cargo",120);capacityMap.put("Sleeper",72);capacityMap.put("AC Chair",66);
        System.out.println("Final Train  formation  \n"+ capacityMap);


    }

}