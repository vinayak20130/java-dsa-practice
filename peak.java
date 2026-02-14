import java.util.*;
public class peak {
    public static int peekaboo(int arr[]) {
        int start = 0;
        int end = arr.length-1;
        while (start<end) {
            int mid = start +(end-start)/2;
            if (arr[mid]<arr[mid+1]) {
                start = mid+1;
            }
            else{
                end = mid;
            }
            
        }
        return start;

    }
    public static void main(String[] args) {
        int hi[]={0,1,2,1};
        System.out.println("the peak is"+peekaboo(hi));
    }
}
