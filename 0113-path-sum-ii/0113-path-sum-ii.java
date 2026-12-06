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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> currList = new ArrayList<>();
        helper(root,targetSum,ans,currList);
        return ans;
    }
    void helper(TreeNode root, int targetSum, List<List<Integer>> ans, List<Integer> currList){
        if(root == null){
            return;
        }
        targetSum -= root.val;
        currList.add(root.val);
        if(targetSum == 0 && root.left == null && root.right == null){
            ans.add(new ArrayList<>(currList));
            currList.removeLast();
            return;
        }
        helper(root.left,targetSum,ans,currList);
        helper(root.right,targetSum,ans,currList);
        currList.removeLast();
    }
}