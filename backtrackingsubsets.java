public class backtrackingsubsets {
    //2^n subsets hote hai
    public static void subString(String str, int i,String ans){
        if (i==str.length()) {
            if (ans=="") {
                System.out.println("null");
            }
            else{
                System.out.println(ans);
            }
            return;
        }
        //yes
        subString(str, i+1, ans+str.charAt(i));
        //no
         subString(str, i+1, ans);
    }
    public static void main(String[] args) {
        String str="abc";
        subString(str, 0, "");
    }

}
