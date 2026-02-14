import java.util.*;
public class swapwithoutthirdvariable {
    public static void doSwap(int x, int y) {
        System.out.println("values before swapping "+x+" "+y);
        x=x^y;
        y=x^y;
        x=x^y;
        System.out.println("values after sawp "+x+" "+y);
    }
    public static void main(String[] args) {
        doSwap(3, 4);
    }
}
