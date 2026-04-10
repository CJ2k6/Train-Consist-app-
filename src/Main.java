import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Bogie ID to search: ");
        String key = sc.nextLine();

        if (list.isEmpty()) {
            throw new IllegalStateException("No bogies available for search");
        }

        boolean found = false;

        for (String id : list) {
            if (id.equals(key)) {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("Bogie Found");
        else
            System.out.println("Bogie Not Found");
    }
}