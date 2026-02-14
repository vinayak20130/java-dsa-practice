import java.util.*;
public class hwtwodarray {
    public static int findingnumbers(int matrix[][],int key) {
        int count =0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if(matrix[i][j]==key){
                    count++;
                }
            }
        }
        return count;
    }
    public static void findingsum(int matrix[][]) {
        int sum =0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if(i==1){
                    sum+=matrix[i][j];
                }
            }
        }
        System.out.println(sum);
    }
    public static void findingtranspose(int matrix[][]) {
        int matrix1[][]= new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                matrix1[j][i]=matrix[i][j];
            }
        }
        printing2darray(matrix1); 
    }

    // public static void findingtranspose1(int matrix[][]) {
    //     int matrix1[][]= new int[matrix.length][matrix[0].length];
    //     for (int i = 0; i < matrix.length; i++) {
    //         for (int j = 0; j < matrix[0].length; j++) {
    //             int temp = matrix[i][j];
    //             matrix[i][j]=matrix1[j][i];
    //             matrix1[j][i]=temp;
    //         }
    //     }
    //     printing2darray(matrix1); 
    // }
    public static void printing2darray(int matrix[][]) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j]+ " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        // int matrix[][]={{4,7,8},{8,8,7}};
        // int key =7;
        // if (findingnumbers(matrix, key)==0) {
        //     System.out.println("element is not present in the array");
        // }
        // else{
        //     System.out.println("the element is present in the array "+findingnumbers(matrix, key)+" times");
        // }
        // int matrix[][]={{1,4,9},{11,4,3},{2,2,3}};
        // findingsum(matrix);
        int matrix[][]={{11,12,13},
                        {21,22,23},
                        {00,00,00}};
        findingtranspose(matrix);  
                     
    }
}
