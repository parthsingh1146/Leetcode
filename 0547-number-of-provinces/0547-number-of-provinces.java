class Solution {
    void dfs(int curr , boolean[] visited , int[][] isConnected){
        for(int i = 1;i<= isConnected.length;i++){
            if(isConnected[curr-1][i-1] == 1){
                if(!visited[i]){
                    visited[i] = true;
                    dfs(i , visited , isConnected);
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n+1];
        int count = 0;
        for(int i = 1;i<=n;i++){
            if(!visited[i]){
                count++;
                visited[i] = true;
                dfs(i , visited , isConnected);
            }
        }
        return count;
    }
}