import java.util.*;

// Custom Exception
class InvalidCapacityException extends Exception {
    InvalidCapacityException(String message) {
        super(message);
    }
}

// Bogie Class
class Bogie {
    String name;
    int capacity;

    Bogie(String name, int capacity) throws InvalidCapacityException {
        if (capacity <= 0) {
            throw new InvalidCapacityException("Capacity must be greater than 0");
        }
        this.name = name;
        this.capacity = capacity;
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        List<Bogie> list = new ArrayList<>();

        try {
            list.add(new Bogie("Sleeper", 72));
            list.add(new Bogie("AC", 50));
            list.add(new Bogie("Chair", 0));
            list.add(new Bogie("First Class", 40));
        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Valid Bogies:");
        for (Bogie b : list) {
            System.out.println(b.name + " - " + b.capacity);
        }
    }
}