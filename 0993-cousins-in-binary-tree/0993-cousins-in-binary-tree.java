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
    int depthX = -1;
    int depthY = -2;
    TreeNode parentX = null;
    TreeNode parentY = null;
    public boolean isCousins(TreeNode root, int x, int y) {
        helper(root,null,x,y,0);
        return depthX == depthY && parentX != parentY;
    }
    void helper(TreeNode node, TreeNode parent, int x, int y, int depth) {
    if (node == null) return;
    if (node.val == x) { 
        parentX = parent; 
        depthX = depth; 
        return; 
    }
    if (node.val == y) {
        parentY = parent; 
        depthY = depth; 
        return; }
    helper(node.left, node, x, y, depth + 1);
    helper(node.right, node, x, y, depth + 1);
    }
}