import java.util.*;

public class rhombus {
    public static void rhombuss(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = n - i; j >= 1; j--) {
                System.out.print(" ");

            }
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

    }

    public static void hollowrhombus(int n) {
        for (int i = 1; i <= n; i++) {
            // for (int j = n - i; j >= 1; j--) {
            // System.out.print(" ");
            // }
            for (int j = 1; j <= n; j++) {
                if (i == 1 || j == 1 || i == n || j == n || i == j) {
                    System.out.print("*");
                }

                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

    }

    public static void diamondpattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = n - i; j >= 1; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i) - 1; j++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
        for (int i = n; i >= 1; i--) {
            for (int j = n - i; j >= 1; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i) - 1; j++) {
                System.out.print("*");
            }
            System.out.println(" ");

        }
    }

    public static void main(String[] args) {
        rhombuss(5);
        hollowrhombus(9);
        diamondpattern(4);
    }
}
