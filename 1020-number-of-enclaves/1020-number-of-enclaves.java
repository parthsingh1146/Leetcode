class Solution {
    private static final int[][] DIRECTIONS = {
        {-1,0},{1,0},{0,-1},{0,1}
    };
    int bfs(Deque<int[]> dq , int[][] grid , boolean[][] visited){
        int count = 0;
        int m = grid.length;
        int n = grid[0].length;
        boolean foundBoundry = false;
        while(!dq.isEmpty()){
            int[] curr = dq.poll();
            if (curr[0] == 0 || curr[0] == m - 1 || curr[1] == 0 || curr[1] == n - 1){
                foundBoundry = true;
            }
            count++;
            for(int[] dir : DIRECTIONS){
                int row = curr[0] + dir[0];
                int col = curr[1] + dir[1];

                if(row >= 0 && row < m && col >= 0 && col < n 
                && !visited[row][col] && grid[row][col] == 1 ){
                    visited[row][col] = true;
                    dq.offer(new int[]{row,col});
                }
            }
        }
        if(foundBoundry) return 0;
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