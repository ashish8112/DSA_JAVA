class Solution {
    void inorder(TreeNode root,int k ,List<Integer>list)
    {
        if(root==null || list.size()>=k)
        return;
        inorder(root.left,k,list);
        list.add(root.val);
        inorder(root.right,k,list);
    }
    public int kthSmallest(TreeNode root, int k) {
        List<Integer>list = new ArrayList<>();
        inorder(root,k,list);
        return list.get(k-1);

    }
}
// Time complexity : O(h+k) if skewed tree and k==n => O(N) 
// Space complexity : O(h+k) // k for list k==n => O(N) 
