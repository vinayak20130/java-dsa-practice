import java.util.Scanner;

public class lab1 {
    public static void dectobina(int n) {
        int bin =0;
        int i =0;
        while (n>0) {
           int rem = n%2;
           if (rem==1) {
            i++;
           }
           n/=2;
        }
        System.out.println("number of ones are :"+i);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        dectobina(n);
    }
}
