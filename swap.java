import java.util.*;
public class swap {
    //function for swapping values
    public static void swap(int a,int b) {
        int temp =a;
         a =b;
         b = temp;
         System.out.println("swap func ka a = "+a);
         System.out.println("swap func ka b = "+b);
    }
    public static void main(String[] args) {
        int a =10;
        int b =5;
        swap(a,b);
        System.out.println("main func ka a ="+a);
        System.out.println("main func ka b = "+b);
    }
}
