import java.util.*;
public class Largestof3no {
     public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        int a = sc.nextInt();
        System.out.println("Enter the second number");
        int b = sc.nextInt();
        System.out.println("Enter the third number");
        int c = sc.nextInt();
        if (a>b && a>c) {
            System.out.println(a+" first number is the largest");
        }
        else if(b>c){
            System.out.println(b+" second number is the largest");
        }
        else{
            System.out.println(c+" Third number is the largest");
        }
    }

}