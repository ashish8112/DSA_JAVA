class BruteSolution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        for(int i=0;i<nums1.length;i++)
        {
            boolean nogreater = true;
            for(int j=0;j<nums2.length;j++)
            {
                if(nums1[i]==nums2[j])
                {
                    
                    for(int k = j+1;k<nums2.length;k++)
                    {
                        if(nums2[k]>nums1[i])
                        {
                            nums1[i]=nums2[k];
                            nogreater=false;
                            break;
                        } 
                    }
                    break;
                }
            }
            if(nogreater)
            nums1[i]=-1;
        }
        return nums1;
    }
}
// Time complexity : O(N*M)
// Space complexity : O(1)



class OptimalSolution { // Approach while looking right side you should see larger elements from where you stand 
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        Stack<Integer> s = new Stack<>();
        for (int i = nums2.length - 1; i > -1; i--) {
            while (!s.isEmpty() && nums2[i] >= s.peek())
                s.pop();
            if (s.isEmpty())
                map.put(nums2[i], -1);
            else
                map.put(nums2[i], s.peek());
            s.push(nums2[i]);
        }
        int[] nextGreater = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++)
            nextGreater[i] = map.get(nums1[i]);
        return nextGreater;
    }
}
// Time complexity : O(N+M)
// Space complexity : O(M)
