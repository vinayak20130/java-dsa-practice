import java.util.*;
public class enteringamultipleof10 {
    public static void main(String[] args) {
        System.out.println("enter the number");
        Scanner sc= new Scanner(System.in);
        do {
            int num=sc.nextInt();
            
            if (num%10==0) {
                break;
            }
            System.out.println(num);
        } while (true);{
            
        }
    }
}
