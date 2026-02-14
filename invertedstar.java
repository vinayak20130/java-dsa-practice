import java.util.*;
public class invertedstar {
   public static void invertedstar1(int n) {
    for (int i = 1; i <= n; i++) {
        //spaces
        for (int j = 1; j <=n-i; j++) {
            System.out.print(" ");
        }
        for (int j = 1; j <=i; j++) {
           System.out.print("*"); 
        }
        System.out.println();
    }
    
   
}
   public static void invertedhalfpyramid(int n) {
    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <=n-i+1; j++) {
            System.out.print(" "+j);
        }
        System.out.println();
    }
    
    
}
public static void flyodstri(int n) {
    int sum =1;
    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <=i; j++) {
            System.out.print(" "+sum);
            sum++;
        }
        System.out.println();
}
}
public static void newttri(int n) {
    for (int i = 1; i <=n; i++) {
        for (int j = 1; j<=i; j++) {
            if ((i+j)%2==0) {
                System.out.print("0");
            }
            else{
                System.out.print("1");
            }
        }
        System.out.println();
    }
    
}
   public static void main(String[] args) {
    invertedstar1(7);
    invertedhalfpyramid(5);
    flyodstri(5);
    newttri(4);
}

}
