import java.util.*;
public class stringBuilder {
    public static void main(String[] args) {
        // int a =20;
        // a.toString();
        //won't work cz ye datatypes pr nhi pre defined classes pr hi kaam krta hai
        Integer a =10;
        a.toString();
        // int ch =a;
        // ch.toString();
        //won't work cz ye datatypes pr nhi pre defined classes pr hi kaam krta hai
        Character ch ='a';
        ch.toString();
        StringBuilder sb =new StringBuilder("");
        //isme 1-1 krke characters ko add krne kae liye += ki jagah .append use hota hai
        for (char ch1 = 'a'; ch1 <= 'z'; ch1++) {
            sb.append(ch1);
        }
        System.out.println(sb);
        System.out.println(sb.length());
        String str ="";
        char ch3='a';
        char ch1='b';
        str+=ch;
        str+=ch1;
       StringBuilder sb3 = new StringBuilder("assasa");
       System.out.println(sb3);
       StringBuilder sb1 =new StringBuilder();
       sb1.append("ass");
       System.out.println(sb1);
       System.out.println(str.charAt(1));
       StringBuilder sb2 =new StringBuilder();
       for (char ch4 = 'a'; ch4 <='z'; ch4++) {
         sb2.append(ch4);
       }
       System.out.println(sb2);
    }
}
