import java.util.*;
public class Getithbit {
    public static int getIthBit(int n,int i){
        int bitMask =1<<i;
        if((n&bitMask)==0){
            return 0;
        }
        return 1;

    }
    public static int setIthBit(int n,int i){
        int bitMask=1<<i;
        return (bitMask|n);
    }
    public static int clearIthBit(int n, int i){
        int bitMask=~(1<<i);
        return (n&bitMask);
    }
    public static void main(String[] args) {
        //isme positioning is accoring to arrays i.e. 0,1,2,3,4
        System.out.println(getIthBit(10, 2));
        System.out.println(setIthBit(10, 0));
        System.out.println(clearIthBit(10,1));
    }
}
