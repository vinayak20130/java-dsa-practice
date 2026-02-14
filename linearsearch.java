import java.util.*;
public class linearsearch {
    public static int linearSearch(int num[],int key) {
        for (int i = 0; i < num.length; i++) {
            if (key==num[i]) {
                return i;
            }
        }
        return -1;
    }
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int numbers[]=new int[5];
    for (int i = 0; i < numbers.length; i++) {
        numbers[i]=sc.nextInt();
    }

    int key =10;
    int index =linearSearch(numbers, key);
    if (index==-1) {
        System.out.println("not found");
    }
    else{
        System.out.println("key is at index "+index);
    }
   } 
}
