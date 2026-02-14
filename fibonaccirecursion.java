public class fibonaccirecursion {
    public static int fib(int n){
        if (n==0||n==1) {
            return n;
        }
        int fbm1=fib(n-1);
        int fbm2=fib(n-2);
        int fn=fbm1+fbm2;
        return fn;
    }
    public static void main(String[] args) {
        System.out.println(fib(7));
    }
}
