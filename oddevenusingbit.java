import java.util.*;
public class oddevenusingbit {
    public static void isEven(int n) {
        int isEven=n&1;
        if (isEven==1) {
            System.out.println("odd");
        }
        else{
            System.out.println("even");
        }
    }
    public static void main(String[] args) {
        isEven(6);
    }
}
