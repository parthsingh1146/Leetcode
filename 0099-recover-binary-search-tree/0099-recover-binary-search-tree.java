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
    public void recoverTree(TreeNode root) {
        Deque<TreeNode> dq = new ArrayDeque<>();
        List<TreeNode> li = new ArrayList<>();
        inorder(root,dq,li);
        TreeNode node1 = li.get(0);
        TreeNode node2 = li.get(li.size() - 1);
        int temp = node1.val;
        node1.val = node2.val;
        node2.val = temp;
    }
    void inorder(TreeNode root ,Deque<TreeNode> dq , List<TreeNode> li){
        if(root == null) return;
        inorder(root.left,dq,li);
        if(!dq.isEmpty() && root.val < dq.peekLast().val){
            li.add(dq.peekLast());
            li.add(root);
        }
        dq.offer(root);
        if(dq.size() > 2){
            dq.poll();
        }
        inorder(root.right,dq,li);
    }
}