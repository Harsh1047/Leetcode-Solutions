class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] chessBoard = new char[n][n];
        
        for (int i = 0; i < n; i++) {
            Arrays.fill(chessBoard[i], '.');
        }
        
        nQueens(0, chessBoard, ans);
        return ans;
    }
    void nQueens(int row, char[][] chessBoard, List<List<String>> ans){
        int n = chessBoard.length;
        if(row == n){
            List<String> currentBoard = new ArrayList<>();
            for(int i=0;i<n;i++) {
                currentBoard.add(new String(chessBoard[i]));
            }
            ans.add(currentBoard);
            return;
        }
        for(int col=0;col<n;col++){
            if(isSafe(row, col, chessBoard)){
                chessBoard[row][col] = 'Q';
                nQueens(row+1, chessBoard, ans);
                chessBoard[row][col] = '.';
            }
        }
    }
    boolean isSafe(int row, int col, char[][] chessBoard){
        int i = row-1;
        while(i>=0){
            if(chessBoard[i][col] == 'Q') return false;
            i--;
        }
        i = row-1;
        int j = col-1;
        while(i>=0 && j>=0){
            if(chessBoard[i][j] == 'Q') return false;
            i--;
            j--;
        }
        i = row-1;
        j = col+1;
        while(i>=0 && j<chessBoard.length){
            if(chessBoard[i][j] == 'Q') return false;
            i--;
            j++;
        }
        return true;
    }
}