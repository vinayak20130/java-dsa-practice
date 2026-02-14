import java.util.Scanner;

public class per {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
            System.out.println("Enter the number of women (n):");
            int n = scanner.nextInt(); // Read the number of women
            System.out.println("Enter the string (k) indicating directions:");
            String k = scanner.next(); // Read the string of directions

            // Declare arrays to store the prefix and suffix counts
            int[] prefixLeft = new int[n];
            int[] suffixRight = new int[n];

            // Calculate prefix of 'L'
            prefixLeft[0] = (k.charAt(0) == 'L') ? 1 : 0;
            for (int i = 1; i < n; i++) {
                prefixLeft[i] = prefixLeft[i - 1] + ((k.charAt(i) == 'L') ? 1 : 0);
            }

            // Calculate suffix of 'R'
            suffixRight[n - 1] = (k.charAt(n - 1) == 'R') ? 1 : 0;
            for (int i = n - 2; i >= 0; i--) {
                suffixRight[i] = suffixRight[i + 1] + ((k.charAt(i) == 'R') ? 1 : 0);
            }

            // Determine the best position and the minimum changes
            int minChanges = Integer.MAX_VALUE;
            int bestPosition = -1;

            for (int i = 0; i < n; i++) {
                int changes = 0;
                if (k.charAt(i) == 'L') {
                    changes = (i < n - 1) ? suffixRight[i] : 0; // Women facing 'R' to the right of i
                } else {
                    changes = (i > 0) ? prefixLeft[i - 1] : 0; // Women facing 'L' to the left of i
                }

                if (changes < minChanges) {
                    minChanges = changes;
                    bestPosition = i + 1; // Convert zero-based index to one-based
                }
            }

            // Print the result for this test case
            System.out.println(bestPosition + " " + minChanges);
        
        
        scanner.close();
    }
}
