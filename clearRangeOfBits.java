import java.util.*;
public class clearRangeOfBits {
    public static void selfClearRangeOfBits(int n,int j,int i){
        //101 001
        while (i<=j) {
            int bitMask=~(1<<i);
            n=n&bitMask;
            i++;
        }
        System.out.println(n);
        
    } 
    public static int clearRangeOfBitss(int n,int j,int i) {
        //100111010011
        //can be divided into two(j=7,i=2)
        //111100000000(~0)<<(j+1)
        //000000000011 (1<<i)-1 "this means odd numbers  we get them by doing 2^n-1 and 1<<i means 2^n"
        //we can |these no. and get
        //111100000011
        //then we can & it with original no. to clear all the bits in range
        int a=((~0)<<(j+1));
        int b=(1<<i)-1;
        int bitMask=a|b;
        return n & bitMask;
    }
    public static void main(String[] args) {
        selfClearRangeOfBits(63, 2,1);
        System.out.println(clearRangeOfBitss(10, 4, 2));
    }
}