public class stairsrecursion {
    public static int stairs(int n) {
        if (n<0) {
            return 0;
            }
        if (n==0) {
            return 1;
            
        }
        int ans=stairs(n-1)+stairs(n-2);
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(stairs(2));
    }
}
