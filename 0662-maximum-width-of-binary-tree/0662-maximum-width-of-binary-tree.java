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
    public int widthOfBinaryTree(TreeNode root) {
        Deque<TreeNode> queueT = new ArrayDeque<>();
        Deque<Integer> queueI = new ArrayDeque<>();
        queueT.offer(root);
        queueI.offer(1);
        int maxDiff = 1;
        while(!queueT.isEmpty()){
            int n = queueT.size();
            int min = queueI.peekFirst();
            for(int i = 0;i<n;i++){
                TreeNode curr = queueT.poll();
                int index = queueI.poll() - min;
                if(curr.left != null){
                    queueT.offer(curr.left);
                    queueI.offer(2 * index + 1);
                }
                if(curr.right != null){
                    queueT.offer(curr.right);
                    queueI.offer(2 * index + 2);
                }
            }
            if(queueI.size() > 1){
                int diff = queueI.peekLast() - queueI.peekFirst() + 1;
                if(diff > maxDiff){
                    maxDiff = diff;
                }
            }
        }
        return maxDiff;
    }
}