/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> currPath = new ArrayList<>();
        List<List<TreeNode>> pathArrs = new ArrayList<>();
        paths(root,p,q,currPath,pathArrs);
        List<TreeNode> pathRootToP = pathArrs.get(0);
        List<TreeNode> pathRootToQ = pathArrs.get(1);
        int i = 0;
        while(i < pathRootToP.size() && i < pathRootToQ.size() 
        && pathRootToP.get(i).val == pathRootToQ.get(i).val){
            i++;
        }
        return pathRootToP.get(i - 1);
    }
    void paths(TreeNode root, TreeNode p , TreeNode q , List<TreeNode> currPath, List<List<TreeNode>> pathArrs){
        if(root == null || pathArrs.size() == 2){
            return;
        }
        currPath.add(root);
        if(root.val == p.val || root.val == q.val){
            pathArrs.add(new ArrayList<>(currPath));
        }
        paths(root.left,p ,q,currPath,pathArrs);
        paths(root.right,p ,q,currPath,pathArrs);
        currPath.removeLast();
    }
}