import java.util.*;

import java.util.*;
public class factorialfunc {
    public static int factorial(int a) {
        int numi=1;
        for (int i = 1; i <= a; i++) {
            numi*=i;
        }
        return numi;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number:");
        int num = sc.nextInt();
        int fac = factorial(num);
        System.out.println("Factorial of given number is "+fac);
        System.out.println(factorial(4));
    }
}
