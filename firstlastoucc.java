import java.util,*;
public class firstlastoucc {
    public static int binarySearchFirstOucc(int arr[], int key) {
        int start = 0;
        int end = arr.length - 1;
        int ans=-1;
        while (start <= end) {
            int mid = start +(end-start) / 2;
            if (arr[mid]==key) {
                ans=mid;
                end = mid-1;
              }
            if (arr[mid]>key) {
                end=mid-1;
            } else {
                start=mid+1;
            }
        }

        return ans;
    }
    public static int binarySearchLastOucc(int arr[], int key) {
        int start = 0;
        int end = arr.length - 1;
        int ans=-1;
        while (start <= end) {
            int mid = start +(end-start) / 2;
            if (arr[mid]==key) {
                ans=mid;
                start=mid+1;
              }
            if (arr[mid]>key) {
                end=mid-1;
            } else {
                start=mid+1;
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        int key =3;
        int arr[]={1,2,3,3,3,5};
        System.out.println("first occurance of the element is at index "+binarySearchFirstOucc(arr, key));
        System.out.println("last occurance of the element is at index "+binarySearchLastOucc(arr, key));
    }
}
