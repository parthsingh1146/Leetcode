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
    boolean checkSame(TreeNode p , TreeNode q){
        if( p == null && q == null ) return true;
        if( p == null || q == null ) return false;
        if(p.val != q.val) return false;
        return checkSame(p.left,q.right) && checkSame(p.right,q.left);
    }
    public boolean isSymmetric(TreeNode root) {
        return checkSame(root.left,root.right);
    }
}