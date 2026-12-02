 class NewDataType{
    TreeNode root;
    int index;
    NewDataType(TreeNode root,int index)
    {
        this.root=root;
        this.index=index;
    }
 }
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        Deque<NewDataType> q = new LinkedList<>();
        q.offer(new NewDataType(root,0));
        int count = 1;
        while(!q.isEmpty())
        {
            int size = q.size();
            for(int i=0;i<size;i++)
            {
                NewDataType temp = q.pollFirst();
                if(temp.root.left!=null)
                q.offer(new NewDataType(temp.root.left,temp.index*2+1));
                if(temp.root.right!=null)
                q.offer(new NewDataType(temp.root.right,temp.index*2+2));
            }
            if(!q.isEmpty())
            count=Math.max(q.peekLast().index-q.peekFirst().index+1,count);
        }
        return count;
    }
}

// Time Complexity : O(N)
// Space Complexity : O(N)
