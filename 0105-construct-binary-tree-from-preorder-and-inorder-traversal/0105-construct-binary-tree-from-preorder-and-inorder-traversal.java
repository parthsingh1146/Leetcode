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
        HashMap<Integer,Integer> mapOfIn = new HashMap<>();
        for(int i = 0;i<inorder.length;i++){
            mapOfIn.put(inorder[i],i);
        }
        return helper(0,preorder.length - 1,0,inorder.length - 1,preorder,mapOfIn);
    }
    TreeNode helper(int preStart ,int preEnd , int inStart , int inEnd, int[] preorder, HashMap<Integer,Integer> mapOfIn){
        if(preStart > preEnd || inStart > inEnd){
            return null;
        }
        int partition = mapOfIn.get(preorder[preStart]);
        TreeNode root = new TreeNode(preorder[preStart]);
        int currPreEnd = preStart + (partition - inStart);
        root.left = helper(preStart + 1 ,currPreEnd ,inStart ,partition - 1, preorder,mapOfIn);
        preStart = currPreEnd + 1;
        root.right = helper(preStart,preEnd ,partition + 1,inEnd, preorder,mapOfIn);
        return root;
    }
}