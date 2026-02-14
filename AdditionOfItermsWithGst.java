import java.util.*;
public class AdditionOfItermsWithGst {
    pub
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        float pen = sc.nextFloat();
        float pencil = sc.nextFloat();
        float eraser = sc.nextFloat();
        float total =(((pen+pencil+eraser)*18)/100)+pen+pencil+eraser;

        System.out.println(total);
        
    }
}
