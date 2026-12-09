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
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        TreeMap<Integer, TreeMap<Integer, List<Integer>>> map = new TreeMap<>();
        helper(root,0,0,map);
        for(int col : map.keySet()){
            List<Integer> currList = new ArrayList<>();
            TreeMap<Integer, List<Integer>> innerMap = map.get(col);
            for(int row : innerMap.keySet()){
                List<Integer> li = innerMap.get(row);
                Collections.sort(li);
                currList.addAll(li);
            }
            ans.add(currList);
        }
        return ans;
    }
    void helper(TreeNode root, int row, int col,TreeMap<Integer, TreeMap<Integer, List<Integer>>> map){
        if(root == null){
            return;
        }
        if(map.containsKey(col)){
            TreeMap<Integer,List<Integer>> innerMap = map.get(col);
            if(innerMap.containsKey(row)){
                List<Integer> li = innerMap.get(row);
                li.add(root.val);
                innerMap.put(row,li);
            }else{
                List<Integer> li = new ArrayList<>();
                li.add(root.val);
                innerMap.put(row,li);
            }
            
        }
        else{
            TreeMap<Integer,List<Integer>> innerMap = new TreeMap<>();
            List<Integer> li = new ArrayList<>();
            li.add(root.val);
            innerMap.put(row,li);
            map.put(col,innerMap);
        }
        helper(root.left,row+1,col-1,map);
        helper(root.right,row+1,col+1,map);
    }
}