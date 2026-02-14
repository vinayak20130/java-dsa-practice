public class placement {
    public static int func(int r, int unit, int arr[]){
        if (arr.length==0) {
            return -1;
        }
        int totalAppetite=r*unit;
        int checker=0;
        int i;
        for ( i = 0; i < arr.length; i++) {
            checker=checker+arr[i];
             if (totalAppetite<=checker) {

                break;
            }

        }
        if (totalAppetite>checker) {
            return 0;
        }
       
        
        return i+1;
    }
     public static int passchecker(char str[],int n){
        int booly=0;
        if (str.length>=4) {
            booly=1;
        }
        if (1<=str[0]&&str[0]<=9) {
                booly=0;
            }
        int i=0;
        while (i<str.length) {
            if (1<=str[i]&&str[i]<=9) {
                booly=1;
            }
            if ('A'<=str[i]&&str[i]<='Z') {
                booly=1;
            }
            if (str[i]==' ') {
                booly=0;
            }
            if (str[i]=='/') {
                booly=0;
            }
            i++;
        }
        return booly;
     }
 public static int operationsBinaryString (String str)
  {
    if (str == null)
      return -1;
    int res = str.charAt (0)- '0' ;
    for (int i = 1; i < str.length ();i++)
      {
	char prev = str.charAt (i);
	  i++;
	if (prev == 'A')
	  res = res & (str.charAt (i)- '0' );
	else if (prev == 'B')
	  res = res | (str.charAt (i)- '0' );
	else
	    res = res ^ (str.charAt (i)- '0' );
      }
    return res;
  }
        public static void main(String[] args) {
            int r=7;
        int arr[]={2, 8, 3 ,5 ,7 ,4 ,1, 2};
        int unit=2;
        
        // calling function
        System.out.println(func(r, unit, arr));
        
        // char str[]={'a','A','1','_','6','7'};
        String str="1C0C1C1A0B1";
        
    //    System.out.println(passchecker(str, str.length));
       System.out.println (operationsBinaryString (str));
    }
     }
        

