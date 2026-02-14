import java.util.*;
public class pascalstriangle {
    public static int factorial(int a) {
        int numi=1;
        for (int i = 1; i <= a; i++) {
            numi*=i;
        }
        return numi;
    }
    public static int binomial(int n, int r) {
        //take as abc for further simplification
        int nfact = factorial(n);
        int rfact = factorial(r);
        int nmrfact = factorial(n-r);

        return nfact/(rfact*nmrfact);

    }
// 0001000
// 0012100
// 013310
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    
        for (int i = 0; i <=n; i++) {
            for (int j = 1; j < n-i+2; j++) {
                System.out.print("*");
            }
         
            // for (int j = 1; j <=1; j++) {
            //     System.out.print("1");
            // }
         
            for (int j = 0; j <=i; j++) {
                System.out.print(binomial(i, j));
            }
            System.out.println();
        }
    
    
   }
}


