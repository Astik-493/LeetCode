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
    ArrayList<Integer> list = new ArrayList<>();
    public void inorder(TreeNode root){
        if(root==null)
            return;
        
        inorder(root.left);
        list.add(root.val);
        inorder(root.right);
    }
    public List<Integer> BS(int x){
          int low = 0;
        int high = list.size() - 1;

        int mini = -1;
        int maxi = -1;

        while(low<=high){
            int mid = low + (high-low)/2;
            if (list.get(mid) == x) {
                mini = list.get(mid);
                maxi = list.get(mid);
                break;
            }

            else if (list.get(mid) < x) {
                mini = list.get(mid);
                low = mid + 1;
            }

            else {
                maxi = list.get(mid);
                high = mid - 1;
            }
        }

        List<Integer> list = new ArrayList<>();
        list.add(mini);
        list.add(maxi);

        return list;
        
    }
    public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
       inorder(root);
        List<List<Integer>> ans = new ArrayList<>();
       for (int x : queries)
            ans.add(BS(x));

        return ans;

    }
}