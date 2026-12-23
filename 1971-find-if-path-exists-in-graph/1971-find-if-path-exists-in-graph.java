class Solution {
    boolean dfs(int i , ArrayList<ArrayList<Integer>> adj ,boolean[] visited , int destination){
        visited[i] = true;
        if(i == destination) return true;
        boolean result = false;
        for(int c : adj.get(i)){
            if(!visited[c])
            result = result || dfs(c , adj, visited,destination);
        }
        return result;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] pair : edges){
            int p1 = pair[0];
            int p2 = pair[1];
            adj.get(p1).add(p2);
            adj.get(p2).add(p1);
        }
        boolean[] visited = new boolean[n];
        return dfs(source , adj , visited , destination);
    }
}