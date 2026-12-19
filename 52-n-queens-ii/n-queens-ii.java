class Solution {
    public int totalNQueens(int n) {
        char[][] chessBoard = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(chessBoard[i], '.');
        }
        return nQueens(0, n, chessBoard);
    }
    int nQueens(int row, int n, char[][] chessBoard){
        if(row == n) return 1;
        int count = 0;
        for(int col = 0; col < n; col++){
            if(isSafe(row, col, chessBoard)){
                chessBoard[row][col] = 'Q';
                count+=nQueens(row + 1, n, chessBoard);
                chessBoard[row][col] = '.';                
            }
        }
        return count;
    }
    boolean isSafe(int row, int col, char[][] chessBoard){
        for (int i = row - 1; i >= 0; i--) {
            if (chessBoard[i][col] == 'Q') return false;
        }
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (chessBoard[i][j] == 'Q') return false;
        }
        for (int i = row - 1, j = col + 1; i >= 0 && j < chessBoard.length; i--, j++) {
            if (chessBoard[i][j] == 'Q') return false;
        }
        return true;
    }
}