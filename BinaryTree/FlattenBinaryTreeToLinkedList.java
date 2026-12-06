
class Solution {
    public TreeNode flat(TreeNode root, TreeNode ans) {
        if (root == null)
            return ans;

        TreeNode left = root.left;
        TreeNode right = root.right;

        ans.right = root;
        root.left = null;

        ans = flat(left, root);
        ans = flat(right, ans);

        return ans;
    }

    public void flatten(TreeNode root) {
        TreeNode dummy = new TreeNode(0);
        flat(root, dummy);
    }
}
