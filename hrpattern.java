import java.util.*;
public class hrpattern {
    public static void rec(int row, int column) {
        for (int i = 1; i <=row; i++) {
            for (int j = 1; j <= column; j++) {
                if (i==row||i==1||j==1||j==column) {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    
    public static void main(String[] args) {
        rec(4, 5);
    }
}
