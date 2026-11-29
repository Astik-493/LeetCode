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
    class Pair {
    int height;
    TreeNode node;

    Pair(int height, TreeNode node) {
        this.height = height;
        this.node = node;
    }
}
    public Pair helper(TreeNode root){
        if(root==null)
            return new Pair(-1,null);

        Pair left = helper(root.left);
        Pair right = helper(root.right);
        int h = 1 + Math.max(left.height,right.height);

        if(left.height > right.height)
            return new Pair(h, left.node);

        else if(right.height > left.height)
            return new Pair(h, right.node);

            return new Pair(h, root);
    }

    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        return helper(root).node;
    }
}