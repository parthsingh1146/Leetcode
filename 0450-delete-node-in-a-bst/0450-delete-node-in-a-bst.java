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
    TreeNode findNode(TreeNode root, int key){
        if(root == null) return null;
        if(root.val == key) return root;
        if(root.val > key) return findNode(root.left , key);
        return findNode(root.right , key);
    }
    TreeNode insertInto(TreeNode leftNode , TreeNode rightNode){
        if(leftNode == null) return rightNode;
        leftNode.right = insertInto(leftNode.right , rightNode);
        return leftNode;
    }
    TreeNode stickWithParent(TreeNode root , int key , TreeNode left){
        if(root == null) return null;
        if(root.val == key) return left;
        if(root.val > key) root.left = stickWithParent(root.left ,key ,left);
        else root.right = stickWithParent(root.right ,key ,left);
        return root;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        // find node
        TreeNode curr = findNode(root,key);
        if(curr == null) return root;
        TreeNode left = curr.left;
        TreeNode right = curr.right;
        curr.left = null;
        curr.right = null;
        // insert into right of leftNode --> rightNode
        TreeNode leftNew = insertInto(left ,right); 
        return stickWithParent(root , key , leftNew);       
    }
}