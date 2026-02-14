import java.util.*;
public class test3 {
    
public static int fib(int num) {    
    int sum =0;
    int sumpre=1;
    int sumpro=1;
    if (num==1) {
        return 0;
    }
    if (num==2) {
        return 1;
    } 
    if (num==3) {
        return 1;
    }
    if (num>=4) {
        
    
    for (int i = 1; i <= num; i++) {
        sum=sumpre+sumpro;
        sumpre=sumpro;
        sumpro=sum;
       
        
    }
    
   }
   return sum;
}
// yn=cyn-1

    public static void main(String[] args) {
       System.out.println(fib(4)); 
    }
}
//sum= sumpre+i for(i=2;i<count;++i)//loop starts from 2 because 0 and 1 are already printed    
