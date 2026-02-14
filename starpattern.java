import java.util.*;
public class starpattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();/* 
        simple star pattern
        for (int line = 1; line <= num; line++) {
            for (int i = 1; i <= line; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
        inverted star pattern
        for (int row = 1; row <= num; row++) {
            for (int col = 1; col = num-row+1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
        half pyramid pattern
        for (int row = 1; row <= num; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(col);
            }
            System.out.println();
        }
        character pattern*/
        char ch ='a';
        for (int row = 1; row <= num; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}
