class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int [] copy = new int [nums.length*2];
        int [] ans = new int [nums.length*2];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<copy.length;i++)
        copy[i]=nums[i%nums.length];
        for(int i=copy.length-1;i>=0;i--)
        {
            while(!st.isEmpty() && copy[i]>=st.peek())
            st.pop();
            if(st.isEmpty())
            {
                ans[i]=-1;
            }
            else{
                ans[i]=st.peek();
            }
            st.push(copy[i]);
        }
        for(int i=0;i<nums.length;i++)
        nums[i]=ans[i];
        return nums;
    }
}

// Time Complexity : O(N) 
// Space complexity : O(N)
