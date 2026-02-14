import java.util.*;
public class ternaryoperator {
    public static void main(String args[]){
        int number =4;
        //ternary operator
       String type= ((number%2==0))?"even":"odd";
       System.out.println(type);
       Scanner sc = new Scanner(System.in);
       int marks = sc.nextInt();
        String ma = (marks>=33)?"pass":"fail";
        System.out.println(ma); 
    }
}
