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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        HashMap<Integer,Integer> inMap = new HashMap<>();
        for(int i = 0; i < inorder.length; i++){
            inMap.put(inorder[i] , i);
        }
        int n = postorder.length;
        return helper(0,n-1,0,n-1,inMap,postorder);
    }
    TreeNode helper(int postStart , int postEnd , int inStart , int inEnd , HashMap<Integer,Integer> inMap , int[] postorder){
        if(postStart > postEnd || inStart > inEnd){
            return null;
        }
        TreeNode root = new TreeNode(postorder[postEnd]);
        int partition = inMap.get(postorder[postEnd]);
        int currPostEnd = postStart + (partition - inStart) - 1;
        root.left = helper(postStart, currPostEnd, inStart, partition - 1 , inMap, postorder);
        root.right = helper(currPostEnd + 1, postEnd - 1 , partition + 1, inEnd, inMap, postorder);
        return root;
    }
}