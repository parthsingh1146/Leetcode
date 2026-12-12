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
    public int findBottomLeftValue(TreeNode root) {
        int[] ans = new int[2];
        helper(root,ans,0);
        return ans[1];
    }
    void helper(TreeNode root, int[] ans, int row){
        if(root == null) return;
        helper(root.right,ans,row+1);
        helper(root.left,ans,row+1);
        if(row >= ans[0]){
            ans[0] = row;
            ans[1] = root.val;
        }
    }
}