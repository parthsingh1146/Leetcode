/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root == null) return "";
        Deque<TreeNode> q = new LinkedList<>();
        StringBuilder sb = new StringBuilder();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode curr = q.poll();
            if(curr == null){
                sb.append("#,");
                continue;
            }
            sb.append(curr.val).append(",");
            q.offer(curr.left);
            q.offer(curr.right);
        }
        return sb.toString();
        
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data.length() == 0) return null;
        String[] arr = data.split(",");
        Deque<TreeNode> q = new LinkedList<>();
        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));
        int index = 1;
        q.offer(root);
        while(!q.isEmpty() && index < arr.length){
            TreeNode curr = q.poll();
            if(!arr[index].equals("#")){
                curr.left = new TreeNode(Integer.parseInt(arr[index]));
                q.offer(curr.left);
            }
            index++;
            if(!arr[index].equals("#")){
                curr.right = new TreeNode(Integer.parseInt(arr[index]));
                q.offer(curr.right);
            }
            index++;
        }
        return root;    
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));