import java.util.*;
public class insertionsort {
    public static void insertionSort(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int curr =arr[i];
            int previous =i-1;
            //finding correct position to insert
            while (previous>=0&&arr[previous]>curr) {
                arr[previous+1]=arr[previous];
                previous--;
            }
            //insertion
            arr[previous+1]=curr;
        }
    }
    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }

    }
    public static void main(String[] args) {
        int ar[]={4,5,3,2,1};
        insertionSort(ar);
        printArray(ar);

    }
    

}
