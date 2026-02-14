import java.util.*;
public class odddeven {
    public static void main(String args[]){
        System.out.println("Enter the number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if (num%2==0) {
            System.out.println("It is even");
        }
        else{
            System.out.println("It is odd");
        }
    }
}
