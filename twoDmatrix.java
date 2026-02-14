import java.util.*;
public class twoDmatrix {
    public static boolean search (int matrix[][],int key){
        int n =matrix.length,m=matrix[0].length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(matrix[i][j]==key){
                    
                    System.out.println("it's present at ("+(i+1)+","+(j+1)+")");
                    return true;
                }
            }
        }
        System.out.println("key not found");
        return false;
    }
    public static int largest(int matrix [][]) {
        int largest=Integer.MIN_VALUE;
        for (int i = 0; i < matrix.length; i++) {
    
            for (int j = 0; j < matrix[0].length; j++) {
                if(matrix[i][j]>largest){
                    largest=matrix[i][j];
                }
            }
        }
        return largest;
    }
    public static int smallest(int matrix [][]) {
        int smallest=Integer.MAX_VALUE;
        for (int i = 0; i < matrix.length; i++) {
    
            for (int j = 0; j < matrix[0].length; j++) {
                if(matrix[i][j]<smallest){
                    smallest=matrix[i][j];
                }
            }
        }
        return smallest;
    }
    public static void main(String[] args) {
        int matrix [][]=new int [3][3];
        int n =matrix.length,m=matrix[0].length;
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();

            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(matrix[i][j]+ " " );
            }
            System.out.println();
        }
        search(matrix, 9);
        System.out.println("the largest number in the matrix is "+largest(matrix));
        System.out.println("the smallest number in the matrix is "+smallest(matrix));
    }
}
