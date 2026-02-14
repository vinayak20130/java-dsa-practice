
public class test5 {
    public static void printTriangle(int n){
        for(int i =0; i<n;i++){
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void printTriangleCount(int n){
        for(int i =0; i<n;i++){
            for (int j = 0; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void printRectangle(int n) {
        for(int i =0; i<n;i++){
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void printRectangleCount(int n) {
        for(int i =0; i<n;i++){
            for (int j = 0; j < n; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int n =5;
        printTriangle(n);
        printTriangleCount(n);
        printRectangle(n);
        printRectangleCount(n);
    }
}
