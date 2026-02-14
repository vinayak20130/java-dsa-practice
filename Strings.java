import java.util.*;
public class Strings {
    public static void printString(String str){
        for (int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i)+ " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        char arr[]={'a','b','c','d'};
        String str="abcd";
        String str2=new String("xyz");
        Scanner sc = new Scanner(System.in);
        String name;
        String nam1e;
        // name=sc.next();
        // name =sc.nextLine();
        // String length = sc.nextLine();
        String namee="tony wony";
        System.out.println(namee.length());
        // System.out.println(name);
        // System.out.println(name);
        //string concatenate
        String firstName="vinayak";
        String lastName="verma";
        String fullName=firstName+" "+lastName;
        System.out.println(fullName.charAt(1));
        if(str.charAt(0)=='a'){
            System.out.println(true);
        }
        printString(fullName);
    }
}
