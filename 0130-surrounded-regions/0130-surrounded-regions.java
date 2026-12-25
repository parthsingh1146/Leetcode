class Solution {
    void bfs(Deque<int[]> dq , char[][] board,boolean[][] visited){
        int[][] directions = {
            {-1,0},{1,0},{0,-1},{0,1}
        };
        List<int[]> li = new ArrayList<>();
        int minI = board.length + 1;
        int maxI = -1;
        int minJ = board.length + 1;
        int maxJ = -1;
        while(!dq.isEmpty()){
            int[] curr = dq.poll();
            int currI = curr[0];
            int currJ = curr[1];
            li.add(new int[]{currI , currJ});
            minI = Math.min(currI , minI);
            maxI = Math.max(currI , maxI);
            minJ = Math.min(currJ , minJ);
            maxJ = Math.max(currJ , maxJ);
            for(int[] dir : directions){
                int i = currI + dir[0];
                int j = currJ + dir[1];
                if(i>=0 && i < board.length && j>= 0 && j<board[i].length && !visited[i][j] &&  board[i][j] == 'O'){
                    visited[i][j] = true;
                    dq.offer(new int[]{i,j});
                }
            }
        }
        if(minI != 0 && maxI != board.length - 1 && minJ != 0 && maxJ != board[0].length - 1){
            for(int[] pos : li){
                board[pos[0]][pos[1]] = 'X';
            }
        }
    }
    public void solve(char[][] board) {
        Deque<int[]> dq = new ArrayDeque<>();
        boolean[][] visited = new boolean[board.length][board[0].length];
        for(int i = 1;i<board.length - 1;i++){
            for(int j = 1;j<board[i].length - 1;j++){
                if(!visited[i][j] && board[i][j] == 'O'){
                    visited[i][j] = true;
                    dq.offer(new int[]{i,j});
                    bfs(dq,board,visited);
                }
            }
        }
    }
}