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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if(preorder.length == 0 || inorder.length == 0){
            return null;
        }
        TreeNode root = new TreeNode(preorder[0]);
        int part = 0;
        int val = preorder[0];
        for(int i = 0;i<inorder.length;i++){
            if(val == inorder[i]){
                part = i;
                break;
            }
        }
        int[] leftPreorder = Arrays.copyOfRange(preorder,1,1+part);
        int[] rightPreorder = Arrays.copyOfRange(preorder,1+part,preorder.length);
        int[] leftInorder = Arrays.copyOfRange(inorder,0,part);
        int[] rightInorder = Arrays.copyOfRange(inorder,part+1,inorder.length);
        root.left = buildTree(leftPreorder,leftInorder);
        root.right = buildTree(rightPreorder,rightInorder);
        return root;
    }
}