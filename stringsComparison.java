import java.util.*;
public class stringsComparison {
    public static void main(String[] args) {
        String str1=("abcd");
        String str2 =("abcd");
        String str3= new String("abcd");
        if (str1==str2) {
            System.out.println(true);
            
        }
        else{
            System.out.println(false);
        }
        if (str1.equals(str3)) {
            System.out.println(true);
            
        }
        else{
            System.out.println(false);
        }
    }
}
