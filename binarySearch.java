import java.util.*;
public class binarySearch {
    public static int bsearch(int arr[], int key) {
        int start =0,end = arr.length-1;
        for (int i = 0; i < arr.length; i++) {
            while (start <= end) {
                int mid = (start +end)/2;
                if (arr[mid] == key) {
                    return mid;
                }
                if (arr[mid]<key) {
                   start = mid + 1; 
                }
                //or else
                if (arr[mid]>key) {
                    end =mid-1;
                }
                
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        int key=6;
        System.out.println(bsearch(arr, key));
    }
}
