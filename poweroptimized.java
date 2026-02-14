public class poweroptimized {
    public static int optpower(int x,int n){
        if (n==0) {
            return 1;
        }
        // if (n%2==1) {
        //    return x*optpower(x, n/2)*optpower(x, n/2);
        // }
        // if(n%2==0){
        //      return optpower(x, n/2)*optpower(x, n/2);
        // }
         int halfpower=optpower(x, n/2);
         int halfpowersq=halfpower*halfpower;
        if (n%2==1) {
           halfpowersq= x*halfpowersq;
        }
        
        return halfpowersq;

        
        
    }
    public static void main(String[] args) {
        System.out.println(optpower(2, 10));
    }
}
