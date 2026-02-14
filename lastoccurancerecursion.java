public class lastoccurancerecursion {
    public static int lastoccurance(int arr[],int i,int key){
        if (arr[arr.length-1-i]==key) {
            return arr.length-i-1;         
        }
        if (i==arr.length-1) {
            return -1;
        }
        return lastoccurance(arr,i+1,key);
    }
    public static void main(String[] args) {
        int arr[]={5,2,3,4,1,6,1,1};
        System.out.println(lastoccurance(arr, 0, 5));
    }
}
