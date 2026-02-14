import java.util.*;
public class functionswithpara {
    public static int sum(int num1, int num2//parameters) {
        int sum = num1+num2;
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sumi=sum(a,b);//arguments
        System.out.println("the sum is: \n"+sumi);
    }
}
