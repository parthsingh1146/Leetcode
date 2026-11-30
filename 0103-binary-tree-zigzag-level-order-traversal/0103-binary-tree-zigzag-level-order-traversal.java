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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        int level = 0;
        if(root == null){
            return ans;
        }
        Deque<TreeNode> dq = new ArrayDeque<>();
        dq.offer(root);
        while(!dq.isEmpty()){
            int n = dq.size();
            LinkedList<Integer> li = new LinkedList<>();
            for(int i = 0;i<n;i++){
                TreeNode curr = dq.poll();
                if(level % 2 != 0){
                    li.addFirst(curr.val);
                }
                else{
                    li.addLast(curr.val);
                }
                if(curr.left != null){
                    dq.offer(curr.left);
                }
                if(curr.right != null){
                    dq.offer(curr.right);
                }
            }
            ans.add(li);
            level++;
        }
        return ans;
    }
}