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
        List<TreeNode> arr = new ArrayList<>();
        kthTraverse(root, arr);

        return arr.get(k - 1).val;
    }

    public void kthTraverse(TreeNode root, List<TreeNode> list) {
        if (root == null) {
            return;
        }

        kthTraverse(root.left, list);
        list.add(root);
        kthTraverse(root.right, list);
    }
}
