import java.util.*;
import java.util.stream.*;

class Bogie {
    String name;
    int capacity;

    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Bogie> list = new ArrayList<>();

        list.add(new Bogie("Sleeper", 72));
        list.add(new Bogie("AC", 50));
        list.add(new Bogie("Sleeper", 72));
        list.add(new Bogie("Chair", 60));
        list.add(new Bogie("AC", 50));

        Map<String, List<Bogie>> grouped =
                list.stream().collect(Collectors.groupingBy(b -> b.name));

        for (String key : grouped.keySet()) {
            System.out.println(key + " : ");
            for (Bogie b : grouped.get(key)) {
                System.out.println("  " + b.name + " - " + b.capacity);
            }
        }
    }
}