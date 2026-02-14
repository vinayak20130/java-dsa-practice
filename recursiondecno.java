import java.util.*;
public class recursiondecno {
    public static void rec(int n){
        if (n==1) {
            System.out.println(n);
            return;
        }
        System.out.println(n);
        rec(n-1);
    }

    public static void asce(int n){
        if (n==1) {
            System.out.println(n);
            return;
        }
        asce(n-1);
        System.out.println(n);
        
    }
    
    public static void main(String[] args) {
        rec(10);
        asce(10);
    }
}
