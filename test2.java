import java.util.*;
public class test2 {
    public static double power(int x, int y) {
        double powhalf=y/2;
        double z =Math.pow(x, powhalf);
        if (y%2==0) {
           return z*z; 
        }
        else
           return z*z*x;
        
        
    }
    public static void main(String[] args) {
        
        System.out.println(power(2, 5));
        
    }
}
