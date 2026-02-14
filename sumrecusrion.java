public class sumrecusrion {
    public static int sum(int n) {
        if (n==1) {
            return 1;
        }
        int sumprev=sum(n-1);
        int sumi =n+sum(n-1);

        return sumi;
    }
    public static void main(String[] args) {
        System.out.println(sum(4));
    }
}
