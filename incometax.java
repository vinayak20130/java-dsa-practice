import java.util.*;

import java.util.*;
public class incometax {
    public static void main(String args[]){
        System.out.println("Enter your salary:\n");
    Scanner sc = new Scanner(System.in);
    float income = sc.nextFloat();
    int tax;
        if (income<500000) {
            tax =0;
        }
        else if(500000<=income && income<1000000){
            tax = (int)(income*0.2);
        }
        else{
            tax = (int)(income*0.3);
        }
        System.out.println("Your tax is :-\n" + tax);
    }   
}
