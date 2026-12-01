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
    public int kthSmallest(TreeNode root, int k) {
        int[] arr = new int[2];
        arr[0] = k;
        kthTraverse(root, arr);
        return arr[1];
    }

    public void kthTraverse(TreeNode root, int[] arr) {
        if (root == null) {
            return;
        }
        
        kthTraverse(root.left, arr);
        arr[0]--;
        if (arr[0] == 0) {
            arr[1] = root.val;
            return;
        }
        kthTraverse(root.right, arr);
    }
}
