import java.util.*;
public class test4 {


    public static void subarr(int arr[]) {
       int ts =0;
       int maxsum=Integer.MIN_VALUE;
       int minsum=Integer.MAX_VALUE;
       
     for (int i = 0; i < arr.length; i++) {
        
        int start = i;
        for (int j = i; j < arr.length; j++) {
            int sum =0;
            int end =j;
            if (arr[i]>arr[j]&&i<j) {
                ts++;
            }
            
          
           
        }
     }
     System.out.println(ts);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int arr[] =new int[m];
        for (int i = 0; i < arr.length;i++) {
            arr[i] = sc.nextInt();
        } 
        subarr(arr);
    }
}


