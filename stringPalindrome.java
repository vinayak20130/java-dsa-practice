import java.util.*;
public class stringPalindrome {
    public static boolean isPalindrome(String letter){
        int n =letter.length();
        for(int i=0;i<letter.length()/2;i++){
            if(letter.charAt(i)!=letter.charAt(n-i-1)){
                return false;
            }
        }
        return true;
       
    }
    public static void main (String[] args){
        String letter =("raccar");
                       //0123456
        System.out.println(isPalindrome(letter));
    }
}
