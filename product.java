import java.util.*;
public class product {
    public static int product (int a, int b) {
        int prod=a*b;
        return prod;
}
    public static void main(String[] args) {
        int a =5;
        int b =6;
        int mul =product(a,b);
        System.out.println("axb ="+mul);
        mul =product(10, 20);
        System.out.println("10x20 ="+mul);
        System.out.println();
    }
}
