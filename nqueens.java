public class nqueens {
    static int count =0;
    public static boolean isSafe(char board[][],int row,int col){
        //vertical up
        for (int i = row-1; i >=0; i--) {
            if (board[i][col]=='Q') {
                return false;
            }
        }
        //diagonal left
        for (int i = row-1,j = col-1; i >=0&&j >=0; i--,j--) {
            if (board[i][j]=='Q') {
                return false;
            }
        }
         //diagonal right
        for (int i = row-1,j = col+1; i >=0 && j < board.length; i--,j++) {
            if (board[i][j]=='Q') {
                return false;
            }
        }
        return true;
    }

    // public static void nQueens(char board[][],int row){
    //     if (row==board.length) {
    //         // printBoard(board);
    //         count++;
    //         return;
    //     }
    //     for (int i = 0; i < board.length; i++) {
    //         if(isSafe(board,row,i)){
    //         board[row][i]='Q';
    //         nQueens(board, row+1);//function call
    //         board[row][i]='x';//backtracking step
    //         }
            
    //     }
    // }

    //to print only one solution for nqueens

    public static boolean nQueens(char board[][],int row){
        if (row==board.length) {
            // printBoard(board);
            count++;
            return true;
        }
        for (int i = 0; i < board.length; i++) {
            if(isSafe(board,row,i)){
            board[row][i]='Q';
            if(nQueens(board, row+1)){//function call
                return true;
            }
            board[row][i]='x';//backtracking step
            }
            
        }
        return false;
    }

    public static void printBoard(char board[][]){
        System.out.println("--------CHESS BOARD-------");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int n=4;
        char board[][]=new char[n][n];
        //initialize 
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j]='x';
            }
        }
        // printBoard(board);
        //nQueens(board,0);
        if(nQueens(board, 0)){
            System.out.println("soln is possible");
            printBoard(board);
        }
        else{
            System.out.println("soln is not possible");
        }
    //    if(count==0){
    //     System.out.println("there are no solutions");
    //    }
    //    else{
    //      System.out.println("the soln is"+count);
    //    }
        
    }
}


