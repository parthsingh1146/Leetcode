class Solution {
    public int islandPerimeter(int[][] grid) {
        int m = grid.length, n = grid[0].length, perimeter = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    perimeter += 4;
                    if (i > 0 && grid[i - 1][j] == 1) perimeter -= 2;
                    if (j > 0 && grid[i][j - 1] == 1) perimeter -= 2;
                }
            }
        }
        return perimeter;
        // int m = grid.length;
        // int n = grid[0].length;
        // Deque<int[]> dq = new ArrayDeque<>();
        // boolean[][] visited = new boolean[m][n];
        // for(int i = 0;i<m;i++){
        //     boolean found = false;
        //     for(int j = 0;j<n;j++){
        //         if(grid[i][j] == 1){
        //             found = true;
        //             dq.offer(new int[]{i , j});
        //             visited[i][j] = true;
        //             break;
        //         }
        //     }
        //     if(found){
        //         break;
        //     }
        // }
        // int count = 0;
        // int[][] directions = {
        //     {-1,0},{1,0},{0,-1},{0,1}
        // };
        // while(!dq.isEmpty()){
        //     int[] curr = dq.poll();
        //     int currX = curr[0];
        //     int currY = curr[1];
        //     for(int[] dir : directions){
        //         int nr = currX + dir[0];
        //         int nc = currY + dir[1];
        //         if(nr < 0 || nr >= m || nc < 0 || nc >= n){
        //             count++;
        //         }
        //         else if(!visited[nr][nc] && grid[nr][nc] == 1){
        //             visited[nr][nc] = true;
        //             dq.offer(new int[]{nr,nc});
        //         }
        //         else if(!visited[nr][nc]){
        //             count++;
        //         }
        //     }
        // }
        // return count;
    }
}