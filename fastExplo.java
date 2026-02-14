import java.util.*;
public class fastExplo {
    public static int fastExplo1(int a,int n) {
        int ans =1;
        while (n>0) {
            if ((n&1)==1) {
                ans*=a;
            }
            a*=a;
            n>>=1;
        }
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(fastExplo1(3, 5));
    }
}
//modular exponeatiation