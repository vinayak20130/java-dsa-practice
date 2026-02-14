import java.util.*;
public class reversethegivenno {
    public static void main(String args[]) {
        //rev=0
        //rev=(rev*10)+lastdigit
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev=0;
        while (n>0) {
            int lastDigit =n%10;
            rev=(rev*10)+lastDigit;
            n/=10;
            
        }
        System.out.println(rev);
    }
}
