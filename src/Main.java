import java.util.*;

public class Main {
    public static void main(String[] args) {

        String[] arr = {"B101", "B205", "B309", "B410"};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Bogie ID to search: ");
        String key = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(key)) {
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