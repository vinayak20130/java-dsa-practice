import java.util.*;
public class firstNonReapeating {
    public static void printNonRepeating(String str){

        int freq[]=new int[26];
        Queue<Character> q=new LinkedList<>();
        for (int i = 0; i < str.length(); i++) {
            char ch=str.charAt(i);
            q.add(ch);
            freq[ch-'a']++;

            while (!q.isEmpty()&&freq[q.peek()-'a']>1) {
                q.remove();
            }
            if (q.isEmpty()) {
                System.out.print("-1"+" ");
            }
            else{
                System.out.print(q.peek()+" ");
            }
        }
    }
    public static void main(String[] args) {
        // array 26 and jo jo char hai wo us index pr increment krna hai and queue mei bhi dalna hai
        //abb check krna hai ki wo letter 1 se zyda baar repeat to nhi ho raha agr hn to queue se nikal dena hai agr nhi to print krwana hai
        //agr nikalte nikalte queue hi empty ho jaati hai to -1
        String str="aabccxb";
        printNonRepeating(str);
    }
}
