import java.util.*;
public class funcoverloading{//using parameters sirf no. of parameters change ho skte hai 
    //func to calculate sum of 2 no.
    public static int sum(int a, int b) {
        return a + b;
    }
    // func to calculate sum of 3 numbers
    public static int sum(int a , int b,int c){
        return a+b+c;
    }
    public static void main(String[] args) {
        System.out.println(sum(5,3));
        System.out.println(sum(4, 5, 8));

    }
}
