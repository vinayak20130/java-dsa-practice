import java.util.*;
public class reversearray {
    public static void arrreverse(int arr[]) {
        int start =0,end = arr.length-1;
        while (start<end) {
            int temp = arr[end];
            arr[end] = arr[start];
            arr[start] = temp;
            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        arrreverse(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
        
    }
}
