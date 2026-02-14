import java.util.*;
public class dectobin {
    public static void dectobina(int n) {
        int myNum =n;
        int pow =0;
        int bin =0;
        int i =0;
        while (n>0) {
           int rem = n%2;
           bin = bin+rem*(int)Math.pow(10,i);
           i++;
           n/=2;
        }
        System.out.println("binary of"+myNum+"is"+bin);
    }
    public static void main(String[] args) {
        dectobina(5);
    }
}

