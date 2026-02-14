import java.util.*;
public class binomialfunc {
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
        /*int num = 1;
        // factorial of n
        for (int i = 1; i <=n; i++) {
            num*=i;
            
        }
        int den =1;
        // factorial of r
        for (int j = 1; j <=r; j++) {
            den*=j;
        }
        // for n-r!
        int denrhs =1;
        for (int k = 1; k <=n-r; k++) {
            denrhs*=k;
        }
        return num/(den*(denrhs));*/
        return nfact/(rfact*nmrfact);

    }
    public static void main(String[] args) {
        System.out.println(binomial(2,1));
        System.out.println(binomial(5, 3));
    }
}

