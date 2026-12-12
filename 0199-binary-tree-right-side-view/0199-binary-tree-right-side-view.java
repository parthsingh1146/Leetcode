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
    void helper(TreeNode root ,int level, ArrayList<Integer> list){
        if(root == null) return;
        if(level == list.size()) list.add(root.val);
        helper(root.right,level+1,list);
        helper(root.left,level+1,list);
    }
    public List<Integer> rightSideView(TreeNode root) {
        ArrayList<Integer> list = new ArrayList<>();
        helper(root,0,list);
        return list;
        // if(root == null)
        // Deque<TreeNode> dq = new ArrayDeque<>();
        // List<Integer> ans = new ArrayList<>();
        // if(root == null){
        //     return ans;
        // }
        // dq.offer(root);
        // ans.add(root.val);
        // while(!dq.isEmpty()){
        //     int n = dq.size();
        //     for(int i = 0;i<n;i++){
        //         TreeNode currNode = dq.poll();
        //         if(currNode.left != null){
        //             dq.offer(currNode.left);
        //         }
        //         if(currNode.right != null){
        //             dq.offer(currNode.right);
        //         }
        //     }
        //     if(!dq.isEmpty()){
        //         ans.add(dq.peekLast().val);
        //     }
        // }
        // return ans;
    }
}