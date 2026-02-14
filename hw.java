import java.util.*;
public class hw {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        String type= ((number>=0))?"positive":"negative";
        System.out.println(type);
        double temp =103.5;
        String fever = (temp>100)?"You have fever":"You don't have fever";
        System.out.println(fever);
        System.out.println("Enther the day");
        int day = sc.nextInt();
        
        switch (day) {
            case 1:System.out.println("Monday");
                
                break;
            case 2:System.out.println("Tuesday");
                
                break;
            case 3:System.out.println("Wednesday");
                
                break;
            case 4:System.out.println("Thursday");
                
                break;
            case 5:System.out.println("friday");
                
                break;
            case 6:System.out.println("Saturday");
                
                break;
            case 7:System.out.println("Sunday");
                
                break;
                        
            default:System.out.println("There is no day");
                break;
                
        }
     
        }
    }
    

