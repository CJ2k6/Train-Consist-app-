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
        list.add(new Bogie("Chair", 60));
        list.add(new Bogie("First Class", 40));
        List<Bogie> filtered = list.stream().filter(b -> b.capacity > 60).collect(Collectors.toList());
        System.out.println("Filtered Bogies:");
        for (Bogie b : filtered) {
            System.out.println(b.name + " - " + b.capacity);
        }
    }
}