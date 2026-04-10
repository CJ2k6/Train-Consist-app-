import java.util.*;

public class Main {
    public static void main(String[] args) {

        String[] arr = {"B101", "B205", "B309", "B410"};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Bogie ID to search: ");
        String key = sc.nextLine();

        int low = 0;
        int high = arr.length - 1;
        boolean found = false;

        while (low <= high) {

            int mid = (low + high) / 2;

            int cmp = key.compareTo(arr[mid]);

            if (cmp == 0) {
                found = true;
                break;
            }
            else if (cmp > 0) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        if (found)
            System.out.println("Bogie Found");
        else
            System.out.println("Bogie Not Found");
    }
}