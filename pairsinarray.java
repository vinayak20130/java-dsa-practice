import java.util.*;
public class pairsinarray {
    public static void pairsinarray(int arr[]) {
        int totalpairs = 0;
        for (int i = 0; i < arr.length; i++) {
            int curr = arr[i];
            for (int j = i+1; j < arr.length; j++) {
                System.out.print("("+curr+","+arr[j]+") ");
                totalpairs++;
            }
        }
        System.out.println();
        System.out.println("total pairs are:-"+totalpairs);
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        pairsinarray(arr);
    }
}
