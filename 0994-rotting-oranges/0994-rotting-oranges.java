class Solution {
    public int orangesRotting(int[][] grid) {
        int pureCount = 0;
        Deque<int[]> queue = new ArrayDeque<>();
        for(int i = 0;i<grid.length;i++){
            for(int j = 0;j<grid[i].length;j++){
                if(grid[i][j] == 1){
                    pureCount++;
                }
                if(grid[i][j] == 2){
                    queue.offer(new int[] {i , j});
                }
            }
        }
        if(pureCount == 0) return 0;
        int minutes = 0;
        while(!queue.isEmpty() && pureCount > 0){
            int n = queue.size();
            for(int k = 0;k<n;k++){
                int[] curr = queue.poll();
                int i = curr[0];
                int j = curr[1];
                if(i+1 < grid.length && grid[i+1][j] == 1){
                    grid[i+1][j] = 2;
                    pureCount--;
                    queue.offer(new int[]{i+1 , j});
                }
                if(i-1 >= 0 && grid[i-1][j] == 1){
                    grid[i-1][j] = 2;
                    pureCount--;
                    queue.offer(new int[]{i-1 ,j});
                }
                if(j+1 < grid[0].length && grid[i][j+1] == 1){
                    grid[i][j+1] = 2;
                    pureCount--;
                    queue.offer(new int[]{i , j + 1});
                }
                if(j-1 >= 0 && grid[i][j-1] == 1){
                    grid[i][j-1] = 2;
                    pureCount--;
                    queue.offer(new int[]{i , j - 1});
                }
            }
            minutes++;
        }
        if(pureCount != 0) return -1;
        return minutes;
    }
}