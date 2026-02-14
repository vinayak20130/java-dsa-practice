import java.util.*;
public class rotatedsortedarray {
    public static int pivotInArray(int arr[]) {
        int start =0;
        int end =arr.length-1;
        while (start<end) {
            int mid = start+(end-start)/2;
            if (arr[mid]>=arr[0]) {
                start =mid+1;
            }
            else{
                end = mid;
            }
        }
        return start;
      }  

      public static int bsearch(int arr[], int key,int s,int e) {
        int start =s,end = e;
        for (int i = 0; i < arr.length; i++) {
            while (start <= end) {
                int mid = start+(end-start)/2;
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

         public static int findelement(int arr [],int k) {
            int pivot =pivotInArray(arr);
            //bs on 1st line
            if (k>=arr[pivot]&&k<=arr.length-1) {
                return bsearch(arr, k, pivot, arr.length-1);
            }
            //bs on second line
            else{
               return bsearch(arr, k, 0, arr.length-1);
            }
        }
        public static void main(String[] args) {
            int arr[]={4,5,1,2,3};
            int key =3;
            System.out.println("element is at index"+findelement(arr,key));
        }
}
