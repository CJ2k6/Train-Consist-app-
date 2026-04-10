import java.util.*;
import java.util.stream.*;

class Bogie {
    String type;
    String cargo;

    Bogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Bogie> list = new ArrayList<>();

        // sample data
        for (int i = 0; i < 100000; i++) {
            list.add(new Bogie("Cylindrical", "Petroleum"));
            list.add(new Bogie("Box", "Coal"));
        }

        // 🔹 LOOP METHOD
        long start1 = System.nanoTime();

        List<Bogie> result1 = new ArrayList<>();
        for (Bogie b : list) {
            if (b.type.equals("Cylindrical")) {
                result1.add(b);
            }
        }

        long end1 = System.nanoTime();

        // 🔹 STREAM METHOD
        long start2 = System.nanoTime();

        List<Bogie> result2 = list.stream()
                .filter(b -> b.type.equals("Cylindrical"))
                .collect(Collectors.toList());

        long end2 = System.nanoTime();

        // OUTPUT
        System.out.println("Loop Time: " + (end1 - start1));
        System.out.println("Stream Time: " + (end2 - start2));
    }
}