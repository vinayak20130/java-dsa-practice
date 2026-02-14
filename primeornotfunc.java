import java.util.*;
public class primeornotfunc {
    public static boolean isPrime(int n) {
        //corner cases
        //1
        //boolean isPrime = true;
        // 2kae case mei i=2 and n=2 sor condition not satisfied to andr hi nhi jayega
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n%i==0) {
                return false;
                //isPrime = false;
                //break;
            }
        } 
       // return isPrime;
       return true;
    }
    public static void primesInRange(int n) {
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i+" ");
            }
         }
    }
    public static void main(String[] args) {
         System.out.println(isPrime(9));
         primesInRange(20);
    }
}
