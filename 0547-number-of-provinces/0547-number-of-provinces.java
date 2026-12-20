class Solution {
    void dfs(int curr , boolean[] visited , int[][] isConnected){
        for(int i = 0;i< isConnected.length;i++){
            if(!visited[i] && isConnected[curr][i] == 1){
                visited[i] = true;
                dfs(i , visited , isConnected);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int count = 0;
        for(int i = 0;i<n;i++){
            if(!visited[i]){
                count++;
                visited[i] = true;
                dfs(i , visited , isConnected);
            }
        }
        return count;
    }
}