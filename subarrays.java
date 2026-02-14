import java.util.*;
public class subarrays {
    public static void subarr(int arr[]) {
       int ts =0;
       int maxsum=Integer.MIN_VALUE;
       int minsum=Integer.MAX_VALUE;
       
     for (int i = 0; i < arr.length; i++) {
        
        int start = i;
        for (int j = i; j < arr.length; j++) {
            int sum =0;
            int end =j;
            for (int k = start; k <=end; k++) {
                System.out.print(arr[k] + " ");
                sum=sum+arr[k];
                
                if (sum>maxsum) {
                    maxsum=sum;
                }
                if (sum<minsum) {
                    minsum=sum;
                }
            }
            ts++;
            System.out.println();
            System.out.println("sum of subarrays: " + sum);
        }
     }
     System.out.println("total no of sub arrays are:-"+ts);
     System.out.println("max sum of subarray: " + maxsum);
     System.out.println("min sum of subarrays: "+minsum);
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        subarr(arr);
    }
}
