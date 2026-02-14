import java.util.*;

import javax.sound.sampled.SourceDataLine;
public class hw2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int num=sc.nextInt();
       /* for sum of odd and even numbers
        int sumeven=0;
        int sumodd=0;
        for (int i = 0; i <= num; i++) {
            //for even numbers
            if (i%2==0) {
                sumeven +=i;
            }
            //for odd numbers
            else{
                sumodd+=i;
            }
        }
        System.out.println("sum of all the even numbers "+sumeven);
        System.out.println("sum of all the odd numbers "+sumodd);
        factorial of given number
        
        int fac=1;
        for (int i = num; i !=0; i--) {
            fac*=i;
        }
        System.out.println("the factorial of "+num+" is: \n"+fac);
        */
        int table=1;
        for (int i = 1; i <=10; i++) {
            table=num*i;
            System.out.println(num+"X"+i+"="+table);
        }
    }   
}
