class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int max = 0;
        int i=0;
        int n = cardPoints.length;
        while(i<=k)
        {
            int sum = 0;
            for(int left=0;left<=i-1;left++)
            sum+=cardPoints[left];
            for(int right = n-(k-i);right<n;right++)
            sum+=cardPoints[right];
            max=Math.max(max,sum);
            i++;
        }
        return max;
    }
}
