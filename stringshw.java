import java.util.*;
import java.util.Arrays;
public class stringshw {
    public static int isVowel(String str){
        int count =0;
        for (int i = 0; i < str.length(); i++) {
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                count++;
            }
        }
        return count;
    }
    public static boolean isAnagram(String str,String str1){
        boolean areSame=false;
        if(str.length()==str1.length()){

        

                char arr1[]=new char[str.length()];
                char arr2[]=new char[str1.length()];
                for (int i = 0; i < arr2.length; i++) {
                    arr1[i]=str.charAt(i);
                    arr2[i]=str1.charAt(i);
                }
                Arrays.sort(arr1);
                Arrays.sort(arr2);
            
                for (int i = 0; i < arr2.length; i++) {
                    if (arr1[i]==arr2[i]) {
                        areSame=true;
                    }
                }
                if(areSame==true){
                    return true;
                }
        }
            return false;

        
    }
   
        public static boolean isAnagram1(String str1, String str2) {
            str1 = str1.toLowerCase();
            str2 = str2.toLowerCase();
        
            if (str1.length() == str2.length()) {
                char[] str1charArray = str1.toCharArray();
                char[] str2charArray = str2.toCharArray();
        
                Arrays.sort(str1charArray);
                Arrays.sort(str2charArray);
        
                return Arrays.equals(str1charArray, str2charArray);
            }
        
            return false;
        }
    
    
    
    public static void main(String[] args) {
        // String str="a,s,d,f,g,h,j,k,l";
        // System.out.println(isVowel(str));
        // String str="ShradhaDidi";String str1="ApnaCollege";String str2="ShradhaDidi";System.out.println(str.equals(str1) +" "+str.equals(str2));
        // String str="ApnaCollege".replace("l","");System.out.println(str);
        String str1 ="heart";//race
        String str2="earth";//care
        System.out.println(isAnagram(str1, str2));
    System.out.println(isAnagram1(str1, str2));
        

    }
}
