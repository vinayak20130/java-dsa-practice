import java.util.*;

public class Trappedrainwatervisualization {
    public static void container(int arr[]) {
        int n = arr.length;
        int left[] = new int[n];
        int right[] = new int[n];

        // Initialize result
        int water = 0;

        // Fill left array
        left[0] = arr[0];
        for (int i = 1; i < n; i++) {
            left[i] = Math.max(left[i - 1], arr[i]);
        }

        // Fill right array
        right[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            right[i] = Math.max(right[i + 1], arr[i]);
        }

        // Calculate the trapped water
        for (int i = 0; i < n; i++) {
            water += Math.min(left[i], right[i]) - arr[i];
        }

        // Visualization
        int max = Arrays.stream(arr).max().getAsInt();
        for (int height = max; height >= 1; height--) {
            for (int i = 0; i < n; i++) {
                if (arr[i] >= height) {
                    System.out.print("|");
                } else if (Math.min(left[i], right[i]) >= height) {
                    System.out.print("W");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        for (int i = 0; i < n; i++) {
            System.out.print("_");
        }

        System.out.println("\nTrapped water: " + water);
    }

    public static void main(String[] args) {
        int arr[] = { 4, 2, 0, 6, 3, 2, 5 };
        container(arr);
    }
}
