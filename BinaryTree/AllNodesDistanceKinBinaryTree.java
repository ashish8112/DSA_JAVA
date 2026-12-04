/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    void markParent(TreeNode root,Map<TreeNode,TreeNode>map)
    {
        Queue<TreeNode>q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty())
        {
            int size = q.size();
            for(int i=0;i<size;i++)
            {
                TreeNode temp = q.poll();
                if(temp.left!=null){
                    q.offer(temp.left);
                    map.put(temp.left,temp);
                }
                if(temp.right!=null)
                {
                    q.offer(temp.right);
                    map.put(temp.right,temp);
                }
            }
        }
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode,TreeNode> parent = new HashMap<>();
        markParent(root,parent);
        Map<TreeNode,Boolean> vis = new HashMap<>();
        vis.put(target,true);
        int level = 0;
        Queue<TreeNode>q = new LinkedList<>();
        q.offer(target);
        while(!q.isEmpty())
        {
            if(level==k)
            break;
            level++;
            int size = q.size();
            for(int i=0;i<size;i++)
            {
                TreeNode temp = q.poll();
                if(temp.left!=null && vis.get(temp.left)==null)
                q.offer(temp.left);
                if(temp.right!=null && vis.get(temp.right)==null)
                q.offer(temp.right);
                if(parent.containsKey(temp) && vis.get(parent.get(temp))==null)
                q.offer(parent.get(temp));
                vis.put(temp,true);
            }
            
        }
        List<Integer>list = new ArrayList<>();
        while(!q.isEmpty())
        list.add(q.poll().val);
        return list;
    }
}

// Time complexity : O(N)
// Space complexity : O(N)
