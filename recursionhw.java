public class recursionhw {
    public static void printIndeces(int arr[],int key,int i) {
        if(i==arr.length){
            return;
        }
        if (arr[i]==key) {
            System.out.println(i+" ");
          
            
        }
        printIndeces(arr,key,i+1);
       // It means that the recursive call is made regardless of whether the condition arr[i] == key is true or false. In this case, the recursive call is always executed for each index, resulting in multiple recursive calls for the same index. This can lead to redundant function calls and potentially incorrect results.
        
    }
    static String str[] ={"zero","one","two","three","four","five","six","seven","eight","nine"};
    public static void engString(int n) {
       
        if (n==0) {
            return;
        }
        int lastDigit=n%10;
        engString(n/10);
        System.out.println(str[lastDigit]+" ");
    }
     public static int length(String str) {
        if (str.length() == 0) {
            return 0;
        }
        // ye statement jonse character ko remove kr rhi hai usi ko count kr rhi hai baad mei
        return length(str.substring(1)) + 1;
    }
    public static void towerOfHanoi(int n,String src,String helper,String dest){
        if (n==1) {
            System.out.println("transfer disc "+n+" from "+src+" to "+dest);
            return;
            
        }
        towerOfHanoi(n-1,src,dest,helper);
        System.out.println("transfer disc "+n+" from "+src+" to "+dest);
        towerOfHanoi(n-1, helper, src, dest);

    }
    
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,7};
        printIndeces(arr, 7, 0);
        int r=12340;
        engString(r);
        String str1="abcdef";
        System.out.println(length(str1));
      towerOfHanoi(3, "A","B","C");

    }
}
