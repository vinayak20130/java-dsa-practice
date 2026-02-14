import java.util.*;
public class temp2 {
    public static void main(String args[]){
        int number =4;
        //ternary operator
       String type= ((number%2==0))?"even":"odd";
       System.out.println(type);
       Scanner sc = new Scanner(System.in);
       int a = 3;
       int b = 4;
       int c =5;

        String ma = (a>b&&a>c)?"a":"b";
        String ma1=(b>c)?"b":"c";

        System.out.println(ma1); 
    }
}