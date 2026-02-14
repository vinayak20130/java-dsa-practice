public class friendspairing {
    public static int friendsPairing(int n) {
        if (n==1||n==2) {
            return n; 
        }
        //choice single
        int fnm1=friendsPairing(n-1);
        //pair 
        int fnm2=friendsPairing(n-2);
        int pairs=(n-1)*fnm2;

        int totWays=fnm1+pairs;
        return totWays;
    }
    public static void main(String[] args) {
        System.out.println(friendsPairing(3));
    }
}
