class Solution {
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for(int i = 0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        List<List<String>> ans = new ArrayList<>();
        solve(n,0,ans,board);
        return ans;
    }
    void solve(int n , int row, List<List<String>> ans, char[][] board){
        if(row == n){
            List<String> curr = new ArrayList<>();
            for(int i = 0;i<n;i++){
                curr.add(new String(board[i]));
            }
            ans.add(curr);
            return;
        }
        for(int col = 0;col<n;col++){
            if(canPlaceAt(board,row,col)){
                board[row][col] = 'Q';
                solve(n,row+1,ans,board);
                board[row][col] = '.';
            }
        }
        return;
    }
    boolean canPlaceAt(char[][] board ,int row , int col){
        // check top
        int r = row;
        int c = col;
        while( r >= 0 ){
            if(board[r][c] == 'Q'){
                return false;
            }
            r--;
        }
        // check top left
        r = row;
        c = col;
        while(r>= 0 && c >= 0){
            if(board[r][c] == 'Q'){
                return false;
            }
            r--;
            c--;
        }
        // check top right
        r = row;
        c = col;
        while(r>= 0 && c < board.length){
            if(board[r][c] == 'Q'){
                return false;
            }
            r--;
            c++;
        }
        return true;
    }
}