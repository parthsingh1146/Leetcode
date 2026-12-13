/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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
    public TreeNode sortedListToBST(ListNode head) {
        int size = 0;
        ListNode temp = head;
        while(temp != null){
            size++;
            temp = temp.next;
        }
        return createSubTree(head, size);
    }
    TreeNode createSubTree(ListNode head , int size){
        if(head == null || size < 1) return null;
        if(size == 1) return new TreeNode(head.val);
        ListNode temp = head;
        for(int i = 0;i<size/2;i++){
            temp = temp.next;
        }
        TreeNode root = new TreeNode(temp.val);
        root.left = createSubTree(head, size/2);
        root.right = createSubTree(temp.next , (size - 1)/2);
        return root;
    }
}