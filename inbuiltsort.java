import java.util.*;
import java.util.Arrays;
import java.util.Collections;
//Onlogn
public class inbuiltsort {
    public static void printArray(Integer arr[]) {
        for (Integer i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }

    }
    public static void main(String[] args) {
        Integer ar[]={3,2,5,4,1};
        // Arrays.sort(ar,Collections.reverseOrder());
        Arrays.sort(ar,0,3,Collections.reverseOrder());
        printArray(ar);

        // reverse(descending order) kae liye collections ka use krna prega
    }
}
