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
    int count =0;
    public int height(TreeNode root){
         if (root == null)
            return 0;

        int left = height(root.left);
        int right = height(root.right);
        int L = 0;
        int R = 0;

        if (root.left != null && root.val == root.left.val)
            L = left + 1;
        if (root.right != null && root.val == root.right.val)
            R = right + 1;

        count = Math.max(count, L + R);
        return Math.max(L, R);
    }
    public int longestUnivaluePath(TreeNode root) {
        count=0;
        height(root);

        return count;
    }
}