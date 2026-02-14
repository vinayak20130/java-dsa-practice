import java.util.*;
public class pivotinarray {
  public static int pivotInArray(int arr[]) {
    int start =0;
    int end =arr.length-1;
    while (start<end) {
        int mid = (start+end)/2;
        if (arr[mid]>=arr[0]) {
            start =mid+1;
        }
        else{
            end = mid;
        }
    }
    return start;
  }  

  public static void main(String[] args) {
    int rte[]={8,10,17,1,3};
    System.out.println("pivot in array "+pivotInArray(rte));
  }
}
