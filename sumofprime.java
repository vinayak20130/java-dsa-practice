import java.util.*;
public class sumofprime {
    public static boolean isPrime(int num) {
        boolean prime = true;
        for (int i = 2; i <=Math.sqrt(num); i++) {
            if (num%i==0) {
                return false;
            }

        }
        return true;
    }
    public static int notPrimeNumbers(int num) {
        
        int sumnotPrime=0;
        for (int i = 1; i <= num; i++) {
            if (isPrime(i)==false) {
                sumnotPrime+=i;
                System.out.println(i);
            }
            
        }
        return sumnotPrime;
    }
    public static int primeNumbers(int num) {
        int sumPrime =0;
        for (int i = 1; i <= num; i++) {
            if (isPrime(i)==true) {
                sumPrime+=i;
                System.out.println(i);
            }
            
        }
        return sumPrime;
    }
    public static void main(String[] args) {
        System.out.println(isPrime(9));
        System.out.println(primeNumbers(9));
        System.out.println(notPrimeNumbers(9));
    }
}
