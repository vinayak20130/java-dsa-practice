import java.util.*;

public class prax {

    public static void printLookupFilesToDelete(String lookupFileName, int num){
        for (int i = 11; i <= num; i++) {
            System.out.print(lookupFileName+"_"+i+".json"+ " ");
        }
    }
    public static void arrangeArr(int arr[]) {
        // int arr[] = { 1, 2, 3, 4, 4, 5, 5, 5 };
        // 5,5,5,4,4,1,2,3
        int newArr[] = new int[arr.length];
        int rep = 0;
        int maxSum = 0;
        ArrayList<Integer> al = new ArrayList<>();
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            newArr[arr[i]]++;

        }
        for (int i = 0; i < newArr.length; i++) {
            maxSum += newArr[i];
            if (max < newArr[i]) {
                max = newArr[i];

            }
        }
        rep = max;
        for (int i = 0; i < maxSum; i++) {

            if (newArr[i] == rep) {
                while (newArr[i] != 0) {
                    al.add(i);
                    newArr[i]--;
                }
                rep--;
            }

        }
        System.out.println(al);
        System.out.println(max);
        printArr(newArr);
    }

    public static void bubbleSort(int arr[]) {
        int temp = arr[0];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        printArr(arr);
    }

    // public static void selectionSort(int arr[]) {
    // for (int i = 0; i < arr.length - i; i++) {
    // // find the max item in the remaining array and swap with last index
    // int last = arr.length - 1 - i;
    // int maxIndex = getMaxIndex(arr, 0, last);
    // swap(arr, maxIndex, last);

    // }
    // printArr(arr);
    // }

    public static int getMaxIndex(int arr[], int start, int end) {
        int max = start;
        for (int i = start; i <= end; i++) {
            if (arr[i] > arr[max]) {
                max = i;
            }
        }
        return max;
    }

    public static void swap(int arr[], int start, int end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }

    static void selectionSort(int arr[]) {
        for (int i = 0; i < arr.length - i; i++) {
            int last = arr.length - i - 1;
            int max = 0;
            // get max
            for (int j = 0; j < arr.length - i; j++) {
                if (arr[max] < arr[j]) {
                    max = j;
                }
            }
            int temp = arr[max];
            arr[max] = arr[last];
            arr[last] = temp;
        }
        printArr(arr);
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    static void insertionSort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j > 0; j--) {
                if (arr[j] < arr[j - 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                }
                else{
                    break;
                }
            }

        }
        printArr(arr);
    }

    public static void main(String[] args) {
        // int arr[] = { 5, 4, 3, 2, 1 };
        // insertionSort(arr);
        int n = 50;
        printLookupFilesToDelete("lookup_data.lookup_data",n);
    }
}
