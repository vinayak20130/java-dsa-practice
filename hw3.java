import java.util.*;
public class hw3 {
    public static boolean repeat(int arr[]) {
        int count =1;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i]==arr[j]) {
                    count++;
                }
            }
            if (count>1) {
                return true;
            }
        }
        return false; // if no repeatition
    }

    public static int stock(int arr[]) {
        int price=Integer.MAX_VALUE;
        int maxprofit=0;
        for (int i = 0; i < arr.length; i++) {
            if (price<arr[i]) {
                int profit=arr[i]-price;
                maxprofit=Math.max(maxprofit,profit);
            }
            else{
                price=arr[i];
            }
        }
        return maxprofit;
    }

    public static int trappedrain(int height[]) {
        int leftmax[] =new int[height.length];
        leftmax[0]=height[0];
        for (int i = 1; i < height.length; i++) {
            leftmax[i]=Math.max(height[i], leftmax[i-1]);
        }
        int n =height.length;
        int rightmax[]=new int[n];
        rightmax[n-1]=height[n-1];
        for (int j = n-2; j >= 0; j--) {
            rightmax[j]=Math.max(rightmax[j+1], height[j]);
        }
        int trappedrainwater =0;
        for (int i = 0; i < height.length; i++) {
        int waterlevel=Math.min(leftmax[i], rightmax[i]);
            trappedrainwater +=waterlevel-height[i];
        }
        return trappedrainwater;
    }
    public static void subarray(int triplets[]) {
        for (int i = 0; i < triplets.length; i++) {
            for (int j = i+1; j < triplets.length; j++) {
                for (int k = j+1; k < triplets.length; k++) {
                    if (triplets[i]+triplets[j]+triplets[k]==0) {
                        System.out.println("["+triplets[i]+","+triplets[j]+","+triplets[k]+"]");
                    }
                }
            }
        }
    }
    public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);
        // int arrength = sc.nextInt();
        // int num[] = new int[arrength];
        // for (int i = 0; i < num.length; i++) {
        //     num[i]=sc.nextInt();
        // }
        // int numr[]={1,2,3,1};
        // System.out.println(repeat(numr));
        // int prices[]={7,7,7,7,7,4};
        // if (stock(prices)<1) {
        //     System.out.println("the profit is 0");
        // }else{
        //     System.out.println(stock(prices));
        // }
        // int height[] ={0,1,0,2,1,0,1,3,2,1,2,1};
        // System.out.println(trappedrain(height));
        int trip[]={-1,0,1,2,-1,-4};
        subarray(trip);
      
    }
}
