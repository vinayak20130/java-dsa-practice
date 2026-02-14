import java.util.*;
public class kadanesrraysum {
    public static void arraysum(int arr[]) {
        int ms =Integer.MIN_VALUE;
        int cs =0;
        for (int i = 0; i < arr.length; i++) {
            cs = cs +arr[i];
            if (cs<0) {
                cs=0;
            }
            ms =Math.max(ms,cs);
        }
        System.out.println("max sum of subarray is " + ms);
    }
    public static void main(String[] args) {
        int arr[]={-1,-2,-3,-4,5,6};
        arraysum(arr);
    }
}
