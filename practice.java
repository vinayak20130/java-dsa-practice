import java.util.*;
public class practice{
    public static void nextGreater(int arr[],int nextGreate[]){
        Stack<Integer> s=new Stack<>();
        for (int i = arr.length-1; i>=0; i--) {
            while (!s.isEmpty()&&arr[i]>=arr[s.peek()]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nextGreate[i]=-1;
            }
            else{
                nextGreate[i]=arr[s.peek()];
            }
            s.push(i);
            
        }
        printArr(nextGreate);
    }

    public static void mergeSort(int arr[],int si,int ei){
        if (si>=ei) {
            return;
            
        }
        int mid =si+(ei-si)/2;
        mergeSort(arr, si, mid);
        mergeSort(arr, mid+1, ei);
        merge(arr,si,mid,ei);
    }
    public static void merge(int arr[],int si,int mid,int ei){
        //ek array jisme mergehokr values jayegi
        int temp[]=new int [ei-si+1];
        //hrek ka iterator initialize krna hai
        int i=si;//left ka
        int j=mid+1;//right ka
        int k=0;//temp array ka
        while(i<=mid&&j<=ei){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
            }
            else{
                temp[k]=arr[j];
                j++;
            }
            k++;
        }
        while (i<=mid) {
                temp[k++]=arr[i++];
            }
        while (j<=ei) {
                temp[k++]=arr[j++];
            }
        for (int k2 = 0; k2 < temp.length; k2++,si++) {
            arr[si]=temp[k2];
        }
    }
    public static void printArr(int arr[]){
         System.out.print("{");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+",");
        }
        System.out.print("}");
    }

    public static int power(int n,int a) {
        if (n==0) {
            return 1;   
        }
        int smallproblem=power(n-1,a);
        int biggerproblem=a*smallproblem;
        return biggerproblem;
    }
    public static int fibseries(int n) {
        if (n==0||n==1) {
            return n;
        }
        int nm1=fibseries(n-1);
        int nm2=fibseries(n-2);
        int nth=nm1+nm2;
        return nth;

       
         
        
    }
     public static int recursum(int n) {
        if (n==0) {
            return 0;
        }
        int summ1=recursum(n-1);
        int sumn=n+recursum(n-1);
        return sumn;
    }
    // public static void printStar(int n){
    //     if (n > 0) {
    //         printStar(n - 1); // Recursive call to print the pattern with n-1 rows
            
    //         for (int i = 0; i < n; i++) {
    //             System.out.print("* ");
    //         }
            
    //         System.out.println(); // Move to the next line after printing each row
    //     }
    // }
        public static float getDis(String str){
            int x=0;
            int y=0;
            for (int i = 0; i < str.length(); i++) {
                char ch=str.charAt(i);
                if (ch=='N') {
                    y++;
                }
                else if (ch=='E') {
                    x++;
                }
                 else if(ch=='W'){
                    x--;
                }
                 else if(ch=='S'){
                    y--;
                }
            }
            int x2=x*x;
                int y2=y*y;
                return (float)Math.sqrt(x2+y2);
        }
        public static void des(int n,int nth){
            if (n==nth) {
                System.out.println("destination reached");
                return;
            }
            des(n+1, nth);
        }
        public static int maxProfit(int arr[]){
            int maxProfi=0;
            int buyPrice=Integer.MAX_VALUE;
            for (int i = 0; i < arr.length; i++) {
                if (buyPrice<arr[i]) {
                    int profit=arr[i]-buyPrice;
                    maxProfi=Math.max(profit,maxProfi);
                }
                else{
                    buyPrice=arr[i];
                }
            }
            return maxProfi;
        }
    
   public static void main(String[] args) {
        System.out.println(recursum(10));
        //    printStar(5);
         System.out.println(power(3,3));
         System.out.println(fibseries(4));
         String path=("WNEENESENNN");
         System.out.println(getDis(path));
         des(1, 10);
         int prices []={7,1,5,3,6,4};
        int arr[]={6,3,9,5,2,8};
        mergeSort(arr, 0, arr.length-1);
        printArr(arr);
        System.out.println(maxProfit(prices));
         int arr2[]={6,8,0,1,3};
        int nextGreate[]= new int [arr2.length];
        nextGreater(arr2, nextGreate);
   }
   
   
   
}