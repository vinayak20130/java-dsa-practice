import java.util.*;
public class test{
    static int gcd(int a, int b)
    {
        if (a == 0)
            return b;
        return gcd(b % a, a);
    }
    public static boolean isPrime(int n) {

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n%i==0) {
                return false;
            }
        }
        return true;
    }
    public static void primesInRange(int z,int n) {
        for (int i = z; i <= n; i++) {
             if (isPrime(i)) {
                System.out.println(i);
            }
        }
        
    }
    public static boolean safePrime(int m,int n) {
        int o=0;
        int p= 0;
        for (int i = 1; i < m; i++) {
            if (m%i==0) {
                o=i;
            }
        }
        for (int i = 1; i < n; i++) {
            if (n%i==0) {
                p=i;
            }
        }
            if (p!=1&&o!=1) {
                return false;
            }
        else{
            return true;
        }
        
    }
    public static void main(String[] args) {
       /*  Scanner sc = new Scanner(System.in);
        System.out.println("enter the 1st range");
        int first = sc.nextInt();
        System.out.println("enter the 2nd range");
        int last = sc.nextInt();
        System.out.println("the range is");
        primesInRange(first,last);
        */
        System.out.println(safePrime(6, 21));
        System.out.println(gcd(3, 30));
    }
}

   
