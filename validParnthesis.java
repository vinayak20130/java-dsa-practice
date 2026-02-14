import java.util.*; 
public class validParnthesis {
    public static boolean isValid(String str){
        Stack<Character> s=new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch=str.charAt(i);
            int count=0;
            //for closing paranthesis
            if (ch==')') {
                while (s.peek()!='(') {
                    s.pop();
                    count++;
                }
                if (count<1) {
                    return true;//duplicate
                }
                else{
                   s.pop();//opening pair
                }
            }
            else{
                s.push(ch);
            }
            

        }
        return false;
    }
    public static void main(String[] args) {
        String str="((a+b))";
        String str1="(a+b)";
        System.out.println(isValid(str));
    }
}
