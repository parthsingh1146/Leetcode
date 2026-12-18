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
    TreeNode deleteAndMerge(TreeNode targetNode){
        if(targetNode.left == null) return targetNode.right;
        if(targetNode.right == null) return targetNode.left;
        TreeNode leftNode = targetNode.left;
        TreeNode newHead = targetNode.left;
        TreeNode rightNode = targetNode.right;
        while(leftNode.right != null){
            leftNode = leftNode.right;
        }
        leftNode.right = rightNode;
        targetNode.left = null;
        targetNode.right = null;
        return newHead;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return null;
        if(root.val > key){
            root.left = deleteNode( root.left , key);
            return root;
        }
        if(root.val < key){ 
            root.right = deleteNode( root.right , key);
            return root;
        }
        // target find
        return deleteAndMerge(root);
    }
}