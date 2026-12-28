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
// Space complexity : O(h+k) // k for list k<=n => O(N) 

class OptimalSolution {
    public TreeNode inorder(TreeNode root,int k , int [] counter)
    {
        if(root==null)
        return null;
        TreeNode left = inorder(root.left,k,counter);
        counter[0]++;
        if(counter[0]>=k)
        return counter[0]==k ? root:left;
        TreeNode right = inorder(root.right,k,counter);
        return right;

    }
    public int kthSmallest(TreeNode root, int k) {
        return inorder(root,k,new int[] {0}).val;
    }
}

// Time complexity : O(h+k) , where k<=N
// Space complexity : O(h) , where h<=N

class OptimalSolutionV2 {
    public void inorder(TreeNode root,int k , int [] counter)
    {
        if(root==null)
        return;
        inorder(root.left,k,counter);
        if(counter[0]>=k)
        return;
        counter[0]++;
        if(counter[0]==k)
        {
            counter[1]=root.val;
            return;
        }
        inorder(root.right,k,counter);

    }
    public int kthSmallest(TreeNode root, int k) {
        int [] counter = {0,0};
        inorder(root,k,counter);
        return counter[1];
    }
}

// Time complexity : O(h+k) , where k<=N
// Space complexity : O(h) , where h<=N
