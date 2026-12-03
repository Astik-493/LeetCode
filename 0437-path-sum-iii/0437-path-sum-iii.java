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
     HashMap<Long, Integer> map = new HashMap<>();
    int count = 0;
    public void dfs(TreeNode root,long sum,int B){
        if(root==null)
            return;
        
        sum+=root.val;
        if(map.containsKey(sum-B))
            count += map.get(sum-B);

        map.put(sum,map.getOrDefault(sum,0)+1);

        dfs(root.left,sum,B);
        dfs(root.right,sum,B);

        map.put(sum, map.get(sum)-1);
    }
    public int pathSum(TreeNode root, int targetSum) {
        count =0;
        map.put(0L,1);
        dfs(root,0L,targetSum);
        return count;
    }
}