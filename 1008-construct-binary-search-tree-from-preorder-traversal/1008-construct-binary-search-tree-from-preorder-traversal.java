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
    TreeNode createBst(int[] preorder , int start , int end){
        if(start > end) return null;
        TreeNode root = new TreeNode(preorder[start]);
        int curr = start + 1;
        while(curr < preorder.length && preorder[curr] < root.val){
            curr++;
        }
        root.left = createBst(preorder , start + 1 , curr - 1);
        root.right = createBst(preorder , curr , end);
        return root;
    }
    public TreeNode bstFromPreorder(int[] preorder) {
        return createBst(preorder , 0 , preorder.length - 1);
    }
}