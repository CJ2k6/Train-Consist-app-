import java.util.*;

public class Main {
    public static void main(String[] args) {

        int[] arr = {72, 50, 60, 40};

        int n = arr.length;

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted Capacities:");
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}