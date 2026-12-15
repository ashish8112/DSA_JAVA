class Solution {
    public boolean canJump(int[] nums) {
        int max  = 0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==0 && i == max&& i!=nums.length-1)
            return false;
            if(nums[i]+i>max)
            max=nums[i]+i;
        }
        return max>=nums.length-1? true: false;
    }
}

// Time Complexity : O(N) 
// Space compleixy : O(1)
