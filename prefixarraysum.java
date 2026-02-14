import java.util.*;
public class prefixarraysum {
    public static void subarr(int arr[]) {
       int ts =0;
       int maxsum=Integer.MIN_VALUE;
       int minsum=Integer.MAX_VALUE;
       int prefix[]=new int[arr.length];
       prefix[0]= arr[0];
       //calculate prefix array
       for (int i = 1; i < prefix.length; i++) {
        prefix[i]= prefix[i-1]+arr[i];
       }
       
     for (int i = 0; i < arr.length; i++) {
        
        int start = i;
        for (int j = i; j < arr.length; j++) {
            int end =j;
            int sum = start == 0?prefix[end]:prefix[end]-prefix[start-1];
            
            /*for (int k = start; k <=end; k++) {
                System.out.print(arr[k] + " ");
                sum=sum+arr[k];     
            }*/
            ts++;
            if (sum>maxsum) {
                maxsum=sum;
            }
            if (sum<minsum) {
                minsum=sum;
            }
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


