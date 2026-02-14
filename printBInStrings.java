public class printBInStrings {
    public static void printBinStrings(int n,int lastPlace,String str) {
        //string are immutable
        if (n==0) {
            System.out.println(str);
            return;           
        }
        printBinStrings(n-1, 0, str+"0");
        if (lastPlace==0) {
             printBinStrings(n-1, 1, str+"1");
        }
    }
    public static void main(String[] args) {
        printBinStrings(3, 0, "");
    }
}

// public class PrintBinStrings {
//     public static void printBinStrings(int n, int lastPlace, StringBuilder sb) {
//         if (n == 0) {
//             System.out.println(sb.toString());
//             return;
//         }
        
//         sb.append("0");
//         printBinStrings(n - 1, 0, sb);
//         sb.deleteCharAt(sb.length() - 1);
        
//         if (lastPlace == 0) {
//             sb.append("1");
//             printBinStrings(n - 1, 1, sb);
//             sb.deleteCharAt(sb.length() - 1);
//         }
//     }

//     public static void main(String[] args) {
//         StringBuilder sb = new StringBuilder();
//         printBinStrings(3, 0, sb);
//     }
// }
