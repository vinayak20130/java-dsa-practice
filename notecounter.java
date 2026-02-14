public class notecounter {
    public static void noteCounter(int n) {
        
            
            System.out.println("notes of 1000 are "+n/1000);
            System.out.println("value of n is "+n);
            n=n%1000;
            System.out.println("notes of 500 are "+n/500);
            System.out.println("value of n is "+n);
            n=n%500;
            System.out.println("notes of 100 are "+n/100);
            n%=100;
            System.out.println("notes of 50 are "+n/50);
            n%=50;
            System.out.println("notes of 10 are "+n/10);
            n%=10;
            System.out.println("notes of 1 are "+n);
    }
    public static void main(String[] args) {
        noteCounter(5623);
    }
}
