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
        helper(root,x,y,0);
        return depthX == depthY && parentX != parentY;
    }
    void helper(TreeNode root, int x, int y,int depth){
        if(root == null) return;
        if(root.left != null){
            if(root.left.val == x){
                parentX = root;
                depthX = depth;
                return;
            }
            if(root.left.val == y){
                parentY = root;
                depthY = depth;
                return;
            }
        }
        if(root.right != null){
            if(root.right.val == x){
                parentX = root;
                depthX = depth;
                return;
            }
            if(root.right.val == y){
                parentY = root;
                depthY = depth;
                return;
            }
        }
        helper(root.left,x,y,depth+1);
        helper(root.right,x,y,depth+1);
    }
}