class Solution {
    int bfs(Deque<int[]> dq , int[][] grid , boolean[][] visited){
        int count = 0;
        int minI = grid.length + 1;
        int maxI = -1;
        int minJ = grid[0].length + 1;
        int maxJ = -1;
        int[][] directions = {
            {-1,0},{1,0},{0,-1},{0,1}
        };
        while(!dq.isEmpty()){
            int[] curr = dq.poll();
            minI = Math.min(curr[0] , minI);
            maxI = Math.max(curr[0] , maxI);
            minJ = Math.min(curr[1] , minJ);
            maxJ = Math.max(curr[1] , maxJ);
            count++;
            for(int[] dir : directions){
                int row = curr[0] + dir[0];
                int col = curr[1] + dir[1];

                if(row >= 0 && row < grid.length && col >= 0 && col < grid[0].length 
                && !visited[row][col] && grid[row][col] == 1 ){
                    visited[row][col] = true;
                    dq.offer(new int[]{row,col});
                }
            }
        }
        if(minI == 0 || maxI == grid.length - 1 || minJ == 0 || maxJ == grid[0].length - 1){
            return 0;
        }
        return count;
    }
    public int numEnclaves(int[][] grid) {
        int m = grid.length;
        if(m < 1) return 0;
        int n = grid[0].length;
        Deque<int[]> dq = new ArrayDeque<>();
        boolean[][] visited = new boolean[m][n];
        int ans = 0;
        for(int i = 1;i<m - 1;i++){
            for(int j = 1;j<n - 1;j++){
                if(!visited[i][j] && grid[i][j] == 1){
                    visited[i][j] = true;
                    dq.offer(new int[]{i,j});
                    int count = bfs(dq ,grid, visited);
                    ans += count;
                }
            }
        }
        return ans;
    }
}