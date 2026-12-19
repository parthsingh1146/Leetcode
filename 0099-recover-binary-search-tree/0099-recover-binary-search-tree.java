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
    TreeNode prev = null;
    public void recoverTree(TreeNode root) {
        List<TreeNode> li = new ArrayList<>();
        inorder(root,li);
        TreeNode node1 = li.get(0);
        TreeNode node2 = li.get(li.size() - 1);
        int temp = node1.val;
        node1.val = node2.val;
        node2.val = temp;
    }
    void inorder(TreeNode root ,List<TreeNode> li){
        if(root == null) return;
        inorder(root.left,li);
        if(prev != null && root.val < prev.val){
            li.add(prev);
            li.add(root);
        }
        prev = root;
        inorder(root.right,li);
    }
}