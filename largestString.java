import java.util.*;
public class largestString {
    public static void main(String[] args) {
        //lexiographically
        String fruits []={"apple","mango","banana"};
        String largest=fruits[0];
        for (int i = 1; i < fruits.length; i++) {
            //compaeTo bhi hota hai
            if (largest.compareToIgnoreCase(fruits[i]) < 0) {
                largest=fruits[i];
                
            }
            
        }
        System.out.println(largest);
    }
}
