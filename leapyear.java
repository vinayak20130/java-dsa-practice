import java.util.*;
public class leapyear {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year"); 
        int year= sc.nextInt();
        /*if (year%4==0) {
         if (year%100==0) {
             if (year%400==0) {
                 System.out.println("it is a leap year");
             }
             else{
             System.out.println("It is not a leap year");
             }
         }
         else{
         System.out.println("It is a leap year");
         }
        }
        else{
         System.out.println("It is not a leap year");
        }*/
        boolean x=(year%4)==0;
        boolean y=(year%100)!=0;
        boolean z=((year%400==0)&&(year%100==0));
        String type =(x&&(y||z))?"It is a leap year":"it is not a leap year";
            System.out.println(type);
        
    }
}
