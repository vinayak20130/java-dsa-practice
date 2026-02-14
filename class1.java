import java.util.*;
public class class1 {
  public static void insertionSort(int arr[]) {
    for (int i = 1; i < arr.length; i++) {
        int curr = arr[i];
        int previous=i-1;
        while (previous>=0&&arr[previous]>curr){
            arr[previous+1]=arr[previous];
            previous--;
        }
        arr[previous+1]=curr;
    }
  }
//   32451
//   32415
//   32145
//   21345
//     12345
  public static void bubblesort(int arr[]) {
    for (int i = 0; i < arr.length-1; i++) {
        int turn=i;
        for (int j = 0; j < arr.length-turn-1; j++) {
            if (arr[j]>arr[j+1]) {
                int temp=arr[j+1];
                arr[j+1]=arr[j];
                arr[j]=temp;
            }
        }
    }
  }
//   3,4,2,5,1
//   34215
//   32145
//   21345
  public static void selectionsort(int arr[]) {
    for (int i = 0; i < arr.length-1; i++) {
        int pos=i;
        for (int j = i+1; j < arr.length; j++) {
            if (arr[j]>arr[pos]) {
              pos=j;
            }
        }
        int temp =arr[pos];
              arr[pos]=arr[i];
              arr[i]=temp; 
        
    }
  }
  public static void printarr(int arr[]) {
    for (int i = 0; i < arr.length; i++) {
        System.out.print(arr[i]+" ");
    }
  }
  public static void main(String[] args) {
    int ar[]={3,4,2,5,1};
    // insertionSort(ar);
    // bubblesort(ar);
    selectionsort(ar);
    printarr(ar);

  }
}