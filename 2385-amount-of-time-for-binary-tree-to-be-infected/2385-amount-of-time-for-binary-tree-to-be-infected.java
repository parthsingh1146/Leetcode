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
    int findInfected(TreeNode startNode , HashMap<TreeNode,TreeNode> parent , HashSet<TreeNode> infected){
        int count = -1;
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(startNode);
        while(!queue.isEmpty()){
            int n = queue.size();
            for(int i = 0;i<n;i++){
                TreeNode curr = queue.poll();
                infected.add(curr);
                if(curr.left != null && !infected.contains(curr.left)){
                    queue.offer(curr.left);
                }
                if(curr.right != null && !infected.contains(curr.right)){
                    queue.offer(curr.right);
                }
                if(parent.get(curr) != null && !infected.contains(parent.get(curr))){
                    queue.offer(parent.get(curr));
                }
            }
            count++;
        }
        return count;
    }
    public int amountOfTime(TreeNode root, int start) {
        TreeNode startNode = findStart(root,start);
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        HashMap<TreeNode,TreeNode> parent = new HashMap<>();
        while(!queue.isEmpty()){
            TreeNode curr = queue.poll();
            if(curr.left != null){
                queue.offer(curr.left);
                parent.put(curr.left,curr);
            }
            if(curr.right != null){
                queue.offer(curr.right);
                parent.put(curr.right,curr);
            }
        }
        HashSet<TreeNode> infected = new HashSet<>();
        return findInfected(startNode,parent,infected);
    }
    TreeNode findStart(TreeNode root , int start){
        if(root == null) return root;
        if(root.val == start) return root;
        TreeNode left = findStart(root.left,start);
        TreeNode right = findStart(root.right,start);
        if(left != null) return left;
        return right;
    }
}