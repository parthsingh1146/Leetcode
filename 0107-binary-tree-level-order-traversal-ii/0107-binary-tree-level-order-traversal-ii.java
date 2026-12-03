/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null){
            return ans;
        }
        Deque<TreeNode> dq = new ArrayDeque<>();
        dq.offer(root);
        helper(dq,ans);
        return ans;
    }
    void helper(Deque<TreeNode> dq , List<List<Integer>> ans){
        if(dq.isEmpty()){
            return;
        }
        int n = dq.size();
        List<Integer> currList = new ArrayList<>();
        for(int i = 0;i < n;i++){
            TreeNode curr = dq.poll();
            currList.add(curr.val);
            if(curr.left != null){
                dq.offer(curr.left);
            }
            if(curr.right != null){
                dq.offer(curr.right);
            }
        }
        helper(dq,ans);
        ans.add(currList);
    }
}