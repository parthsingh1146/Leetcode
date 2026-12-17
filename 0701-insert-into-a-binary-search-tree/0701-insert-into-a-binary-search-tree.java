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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null) return new TreeNode(val);
        helper(root,null,val);
        return root;
    }
    void helper(TreeNode root ,TreeNode parent, int val){
        if(root == null){
            root = new TreeNode(val);
            if(val > parent.val) parent.right = root;
            else parent.left = root;
            return;
        }
        if(root.val < val){
            helper(root.right,root,val);
        }
        else helper(root.left,root,val);
    }
}