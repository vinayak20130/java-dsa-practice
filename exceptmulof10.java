import java.util.*;
public class exceptmulof10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("enter the number");
            int num = sc.nextInt();
            if (num%10==0) {
                continue;
            }
            System.out.println("your number is:"+num);
        } 
        while (true);
      
       
        
    }
}
