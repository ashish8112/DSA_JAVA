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
    public TreeNode flat(TreeNode root,TreeNode ans)
    {
        if(root==null)
        return ans;
        
        TreeNode left = root.left;
        TreeNode right = root.right;
        
        ans.right=root;
        root.left = null;
        root.right=null;
        
        ans=flat(left,ans.right);
        ans=flat(right,ans);
        
        return ans;
    }
    public void flatten(TreeNode root) {
        TreeNode dummy = new TreeNode();
        flat(root,dummy);
    }
}
// Time complexity : O(N) 
// Space complexity : O(h) which can be O(N) if it skewed tree 
