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
    int maxSum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        pathSum(root);
        return maxSum;
    }
    int pathSum(TreeNode root){
        if(root == null) return 0;
        int leftSum = Math.max(0,pathSum(root.left));
        int rightSum = Math.max(0,pathSum(root.right));
        int currSum = root.val + leftSum + rightSum;
        if(currSum > maxSum) maxSum = currSum;
        return root.val + Math.max(leftSum,rightSum);
    }
}