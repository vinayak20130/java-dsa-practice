import java.util.*;
public class funcover2 {
    //function overloading using data types
    //func to calculate integer sum
    public static int sum(int a, int b) {
        return a+b;
    }
    public static float sum(float a, float b) { 
        return a+b;    
    }
    public static void main(String[] args) {
        System.out.println(sum(3,5));
        System.out.println(sum(3.8f, 4.7f));
    }
}
