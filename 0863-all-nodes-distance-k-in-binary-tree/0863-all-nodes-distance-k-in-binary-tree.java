/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        ArrayList<Integer> ans = new ArrayList<>();
        HashMap<TreeNode,TreeNode> parent = new HashMap<>();
        HashMap<TreeNode,Boolean> visited = new HashMap<>();
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int n = queue.size();
            for(int i = 0;i<n;i++){
                TreeNode curr = queue.poll();
                visited.put(curr,false);
                if(curr.left != null){
                    queue.offer(curr.left);
                    parent.put(curr.left,curr);
                }
                if(curr.right != null){
                    queue.offer(curr.right);
                    parent.put(curr.right,curr);
                }
            }
        }
        dfs(target,k,parent,visited,ans);
        return ans;
    }
    void dfs(TreeNode temp, int k , HashMap<TreeNode,TreeNode> parent ,HashMap<TreeNode,Boolean> visited, ArrayList<Integer> ans){
        if(temp == null) return;
        if(visited.get(temp)) return;
        visited.put(temp,true);
        if(k == 0) {
            ans.add(temp.val);
            return;
        }
        // left traversal , right traversal , parent traversal
        dfs(temp.left,k - 1,parent,visited,ans);
        dfs(temp.right,k - 1,parent,visited,ans);
        if(parent.containsKey(temp)){
            dfs(parent.get(temp),k - 1,parent,visited,ans);
        }
    }
}