public class firstoccurancerecursion {
    public static int firstOccurance(int arr[],int i,int key) {
        if (key==arr[i]) {
            return i;
        }
        if (i==arr.length-1) {
            return -1;
        }
        return firstOccurance(arr,i+1,key);
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        System.out.println(firstOccurance(arr, 0, 5));
    }
}
