import java.util.*;
public class setBits {
    public static int countSetBits(int n){
        int count = 0;
        for (int i = 0; n>0; i++) {
            if ((n&1)==1) {
                count++;
            }
            n=n>>1;
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println(countSetBits(31));
    }
}
