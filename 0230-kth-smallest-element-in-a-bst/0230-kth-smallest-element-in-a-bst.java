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
    int ans = 0;
    public int kthSmallest(TreeNode root, int k) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        helper(root,k,queue);
        for(int i = 1;i<k;i++){
            queue.poll();
        }
        return queue.peek();
    }
    void helper(TreeNode root , int k , PriorityQueue<Integer> queue){
        if(root == null){
            return;
        }
        helper(root.left,k,queue);
        queue.offer(root.val);
        helper(root.right,k,queue);
    }
}