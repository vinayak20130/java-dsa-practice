import java.util.*;
public class funchw {
    public static int avgof3(int a, int b, int c) {
        return (a+b+c)/3;
    }
    public static boolean isEven(int a) {
        if (a%2==0) {
            return true;
        }
        return false;
    }
    public static boolean palindrome(int num) {
        int in=num;
        int rev =0;
        while (num>0) {
            int lastDigit=num%10;
            rev =( rev*10)+lastDigit;
            num/=10;
        }
        if (in==rev) {
           return true;
            
        }
        return false;
    }
    public static int sumofdigit(int n) {
        int sum =0;
        while (n>0) {
            int lastDigit = n%10;
            sum += lastDigit;
            n/=10;
            
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(avgof3(5, 5, 5)); 
        System.out.println(avgof3(6, 7, 8));
        System.out.println(isEven(8));
        System.out.println(palindrome(121));
        System.out.println(palindrome(321));
        System.out.println(Math.min(-2, 3));
        System.out.println(Math.max(5, 55));
        System.out.println(Math.sqrt(9));
        System.out.println(Math.pow(10,2));
      
        System.out.println(Math.abs(6.6));
        System.out.println(sumofdigit(123));

    }
}
