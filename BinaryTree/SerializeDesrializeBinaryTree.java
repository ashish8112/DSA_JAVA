/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if (root == null)
            return "#null";
        Queue<TreeNode> q = new LinkedList<>();
        StringBuilder ans = new StringBuilder();
        q.offer(root);
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode temp = q.poll();
                if (temp == null) {
                    ans.append("#");
                    ans.append("null");
                } else {
                    ans.append("#");
                    ans.append(temp.val);
                    q.offer(temp.left);
                    q.offer(temp.right);
                }
            }
        }
        return ans.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data.equals("#null"))
            return null;
        boolean negative = false;
        int num = 0;
        int i = 1;
        while (data.charAt(i) != '#') {
            char ch = data.charAt(i++);
            if (ch == '-')
                negative = true;
            else
                num = num * 10 + (ch - '0');
        }
        i++;
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode root = (negative) ? new TreeNode(-num) : new TreeNode(num);
        q.offer(root);
        while (!q.isEmpty() && i < data.length()) {
            TreeNode temp = q.poll();
            int left = 0;
            boolean leftNegative = false;
            while (i<data.length() && data.charAt(i) != 'n' && data.charAt(i) != '#') {
                char ch = data.charAt(i++);
                if (ch == '-')
                    leftNegative = true;
                else
                    left = left * 10 + (ch - '0');
            }
            if(i>=data.length())
            break;
            if (data.charAt(i) == 'n') {
                i = i + 5;
            } else {
                temp.left = (leftNegative) ? new TreeNode(-left) : new TreeNode(left);
                q.offer(temp.left);
                i++;
            }

            int right = 0;
            boolean rightNegative = false;
            while (i<data.length() && data.charAt(i) != 'n' && data.charAt(i) != '#') {
                char ch = data.charAt(i++);
                if (ch == '-')
                    rightNegative = true;
                else
                    right = right * 10 + (ch - '0');
            }
             if(i>=data.length())
            break;
            if (data.charAt(i) == 'n')
                i = i + 5;
            else {
                temp.right = (rightNegative) ? new TreeNode(-right) : new TreeNode(right);
                q.offer(temp.right);
                i++;
            }
        }
        return root;
    }
}

// Time Complexity : O(N) for both function 
// Space Complexity : O(N) for both function 

// Serialize psuedo code , note : Even if a node is null, you serialize it, but you don't add its children to the queue.

/* FUNCTION serialize(root):

    IF root is NULL:
        RETURN "#null"

    Create an empty Queue
    Create an empty StringBuilder

    Insert root into Queue

    WHILE Queue is not empty:

        size = Queue size

        REPEAT size times:

            temp = Remove front node from Queue

            IF temp is NULL:
                Append "#null" to StringBuilder

            ELSE:
                Append "#" + temp.value to StringBuilder

                Insert temp.left into Queue
                Insert temp.right into Queue

    RETURN StringBuilder as String
  */

// Deserialize Psuedo Code 

/* FUNCTION deserialize(data):

    IF data == "#null":
        RETURN NULL

    Initialize pointer i at first character after "#"

    Extract root value:
        Read characters until next "#"
        Handle negative sign
        Convert extracted value to integer

    Create root node using extracted value

    Create an empty Queue
    Insert root into Queue

    WHILE Queue is not empty AND i < data.length:

        parent = Remove front node from Queue

        // Process LEFT child

        Initialize left value = 0
        Initialize leftNegative = false

        Read characters from data using i
        UNTIL character is 'n' OR '#'

            IF character == '-':
                leftNegative = true
            ELSE:
                leftValue = leftValue * 10 + digit

            Move i forward

        IF current token is "null":
            Move i forward by 5 characters
        ELSE:
            IF leftNegative:
                leftValue = -leftValue

            Create left child
            Attach it to parent.left
            Insert left child into Queue
            Move i past "#"

        // Process RIGHT child

        Initialize right value = 0
        Initialize rightNegative = false

        Read characters from data using i
        UNTIL character is 'n' OR '#'

            IF character == '-':
                rightNegative = true
            ELSE:
                rightValue = rightValue * 10 + digit

            Move i forward

        IF current token is "null":
            Move i forward by 5 characters
        ELSE:
            IF rightNegative:
                rightValue = -rightValue

            Create right child
            Attach it to parent.right
            Insert right child into Queue
            Move i past "#"

    RETURN root */
