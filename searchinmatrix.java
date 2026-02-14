import java.util.*;
public class searchinmatrix {
    //search from bottom left
    public static boolean staircaseSearch(int matrix[][],int key){
        int row=0, col=matrix[0].length-1;
        while(row<matrix.length&&col>=0){
            if(matrix[row][col]==key){
                System.out.println("element is present at ("+row+","+col+")");
                return true;
            }
            else if(key>matrix[row][col]){
                row++;
            }
            else{
                col--;
            }

        }
        System.out.println("key not found");
        return false;
    }
    //search from top rght
    public static boolean staircase2(int matrix[][],int key) {
        int row=matrix.length-1,col=0;
        while(col<matrix[0].length && row>=0){
            if (matrix[row][col]==key) {
                System.out.println("element is present at ("+row+","+col+")");
                return true;
            }
            else if(key>matrix[row][col]){
                col++;
            }
            else{
                row--;
            }
        }
        System.out.println("key not found");
        return false;
    }
    public static void main(String[] args) {
        int matrix[][]={{1,20,30,40},{15,25,34,45},{27,29,37,48},{32,33,39,50}};
        int key =33;
        staircaseSearch(matrix, key);
        staircase2(matrix, key);
    }
}
