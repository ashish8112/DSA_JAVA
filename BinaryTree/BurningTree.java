/* Structure of binary tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}*/

class Solution {
    public Node markParent(Node root,Map<Node,Node>map,int target,Node dummyNode)
    {
        if(root==null)
        return dummyNode;
        
        if(root.data==target)
        dummyNode = root;
        
        if(root.left!=null)
        map.put(root.left,root);
        if(root.right!=null)
        map.put(root.right,root);
        
        dummyNode = markParent(root.left,map,target,dummyNode);
        dummyNode = markParent(root.right,map,target,dummyNode);
        return dummyNode;
    }
    public int minTime(Node root, int target) {
        Map<Node,Node>map = new HashMap<>();
        Node targetNode = markParent(root,map,target,null);
        Set<Node>vis = new HashSet<>();
        Queue<Node> q = new LinkedList<>();
        q.offer(targetNode);
        int time = 0;
        while(!q.isEmpty())
        {
            int size = q.size();
            time++;
            for(int i=0;i<size;i++)
            {
                Node temp = q.poll();
                if(temp.left!=null && !vis.contains(temp.left))
                q.offer(temp.left);
                if(temp.right!=null && !vis.contains(temp.right))
                q.offer(temp.right);
                if(map.containsKey(temp) && !vis.contains(map.get(temp)))
                q.offer(map.get(temp));
                vis.add(temp);
            }
        }
        return time-1; // because last level already burned but it checks for child and remove all nodes from last level from queue but it increment the time 
        
    }
}

// Time complexity : O(N) 
// Space complexity : O(N)
