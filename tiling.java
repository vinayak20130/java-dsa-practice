public class tiling {
    public static int tilingsol(int n){
        if (n==0||n==1) {
            return 1;
        }
        int nm1=tilingsol(n-1);
        int nm2=tilingsol(n-2);
        int total=nm1+nm2;
        return total;
    }
    public static void main(String[] args) {
        System.out.println(tilingsol(3));
    }
}
