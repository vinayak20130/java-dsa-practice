import java.util.*;
public class tempfile {

    public 
    public static void main(String[] args) {
        boolean isPrime = true;
        int num=9;
        for (int i = 2; i <num; i++) {     
            if (num%i==0) {
                isPrime=false;
            }
            
        }
        if (isPrime==false) {
            System.out.println("it is not prime");
        } else {
            System.out.println("it is prime");
        }
        
        
        
    }
    
}