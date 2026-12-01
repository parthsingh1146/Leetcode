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
    public boolean isSymmetric(TreeNode root) {
        // level Order Traversal
        if(root == null){
            return true;
        }
        Deque<TreeNode> dq = new ArrayDeque<>();
        dq.offer(root);
        while(!dq.isEmpty()){
            int n = dq.size();
            List<Integer> li = new ArrayList<>();
            for(int i = 0;i<n;i++){
                TreeNode curr = dq.poll();
                if(curr.left != null){
                    dq.offer(curr.left);
                    li.add(curr.left.val);
                }
                else{
                    li.add(-101);
                }
                if(curr.right != null){
                    dq.offer(curr.right);
                    li.add(curr.right.val);
                }
                else{
                    li.add(-101);
                }
            }
            int start = 0;
            int end = li.size() - 1;
            while(start < end){
                if(li.get(start) != li.get(end)){
                    return false;
                }
                start ++;
                end --;
            }
        }
        return true;
    }
}