import java.util.*;
public class loops {
    public static void main(String args[]) {
        /*while
         * do while
         * for
         */
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the number");
        int num = sc.nextInt();
        int n=1;
        int sum=0;
        while(n<=num){
          //  System.out.println("Hello World");
          //  System.out.println(n);
            sum+=n;
            n++;
        }
        System.out.println(sum);
    }
}
