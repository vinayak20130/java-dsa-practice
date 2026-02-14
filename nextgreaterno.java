import java.util.*;
public class nextgreaterno {
    // public static void nextGreater(int arr[]){
    //     for (int i = 0; i < arr.length; i++) {
    //         int curr=arr[i];
    //         int nextGreater=-1;
    //         for (int j = i+1; j < arr.length; j++) {
    //             if (arr[j]>curr) {
    //                 nextGreater=arr[j];
    //                 break;
    //             }
    //         }
    //         arr[i]=nextGreater;

    //     }
    //     printArr(arr);
    // }
    public static void nxtGreaterStack(int arr[],int nextGreater[]){
        Stack<Integer> s= new Stack<>();
        for (int i = arr.length-1; i >=0; i--) {
            while (!s.isEmpty()&&arr[i]>=arr[s.peek()]) {
                s.pop();
            }
            if (s.isEmpty()) {
            nextGreater[i]=-1;
            }
            else{
                nextGreater[i]=arr[s.peek()];
            }
            s.push(i);
        }
        printArr(nextGreater);
    }
    public static void printArr(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[]={6,8,0,1,3};
        int nextGreater[]= new int [arr.length];
        // nextGreater(arr);
        nxtGreaterStack(arr,nextGreater);
        

    }
}
