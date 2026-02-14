import java.util.*;
public class tempcode {
    public static int linearsearch(int n[],int key) {
        for (int i = 0; i < n.length; i++) {
            if (n[i] == key) {
                return i;
                
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = new int [5];
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the elemets of array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("enter the element which you waant to find");
        int key = sc.nextInt();
        int output=linearsearch(arr, key);
        if (output==-1) {
            System.out.println("element is not present in the array");
            
        }
        else{
            System.out.println("element is at "+output+" position");
        }
    }
}
