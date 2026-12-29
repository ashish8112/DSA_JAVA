// Note: Inorder Traversal of Binary Search Tree is always in ascending sorted 

class Solution {
    public boolean isValid(TreeNode root,List<Integer>list)
    {
        if(root==null) return true;
        if(root.left!=null && root.left.val >= root.val) return false;
        if(root.right!=null && root.right.val <= root.val) return false;
        boolean left = isValid(root.left,list);
        if(left==false) return false;
        if(list.size()!=0 && list.get(list.size()-1)>= root.val) return false; 
        list.add(root.val);
        boolean right = isValid(root.right,list);
        if(right==false) return false;
        return true;
    }
    public boolean isValidBST(TreeNode root) {
        List<Integer> list =  new ArrayList<>();
        return isValid(root,list);

    }
}
