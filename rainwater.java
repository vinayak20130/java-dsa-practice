import java.util.*;
public class rainwater {
    public static int trappedrainwater(int height[]) {
        //calculate left max boundary - array
        int leftmax[] = new int[height.length];
        leftmax[0] = height[0];
        for (int i = 1; i < height.length; i++) {
            leftmax[i]=Math.max(height[i],leftmax[i-1]);
        }
        //calculate right max boundary
        int n =height.length;
        int rightmax[] = new int[n];
        rightmax[n-1]=height[n-1];
        for (int j = n-2; j >= 0; j--) {
            rightmax[j] = Math.max(rightmax[j+1],height[j]);
        }
        //find minimum of both
        int trappedrainwater =0;
        for (int i = 0; i < height.length; i++) {
           int waterlevel=Math.min(leftmax[i],rightmax[i]);
           //trapped water =trapped water+(minimum-height of bulding)*width
           trappedrainwater+=waterlevel-height[i];
        }
        
        return trappedrainwater;
    }
    public static void main(String[] args) {
        int arr[]= {4,2,0,6,3,2,5};
        System.out.println("trapped rain awter is "+trappedrainwater(arr));
    }
}
