public class factorialrecu {

    public static int factorial(int n) {    
        if (n==0){
            return 1;
        }
        // int fnm1 =factorial(n-1); this line is not necessary coz of left to right associativity
        int fn = n*factorial(n-1);
        return fn;
        
    }
//     Initial call: factorial(4)

// n = 4
// n is not equal to 0, so we proceed to the recursive step.
// Recursive call 1: factorial(3)

// n = 3
// n is not equal to 0, so we proceed to the recursive step.
// Recursive call 2: factorial(2)

// n = 2
// n is not equal to 0, so we proceed to the recursive step.
// Recursive call 3: factorial(1)

// n = 1
// n is not equal to 0, so we proceed to the recursive step.
// Recursive call 4: factorial(0)

// n = 0
// n is equal to 0, so the base case is reached.
// The result 1 is returned.
// Recursive call 3:

// n = 1
// The result from the previous call is 1.
// fn = 1 * 1 = 1
// The result 1 is returned.
// Recursive call 2:

// n = 2
// The result from the previous call is 1.
// fn = 2 * 1 = 2
// The result 2 is returned.
// Recursive call 1:

// n = 3
// The result from the previous call is 2.
// fn = 3 * 2 = 6
// The result 6 is returned.
// Initial call:

// n = 4
// The result from the previous call is 6.
// fn = 4 * 6 = 24
// The final result 24 is returned.
    public static void main(String[] args) {
        System.out.println(factorial(5));
    }
}
