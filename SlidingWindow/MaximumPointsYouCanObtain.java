class BruteSolution {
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

// Time complexity : O(K^2)
// Space complexity : O(1)

class OptimalSolution {
    public int maxScore(int[] cardPoints, int k) {
        int lsum=0;
        int rsum =0;
        for(int i=0;i<k;i++)
        lsum+=cardPoints[i];
        int maxSum = lsum;
        int n = cardPoints.length-1;
        for(int i=k-1;i>=0;i--)
        {
            lsum-=cardPoints[i];
            rsum+=cardPoints[n--];
            maxSum=Math.max(maxSum,lsum+rsum);
        }
        return maxSum;
    }
}


class OptimalSolutionV2 {
    public int maxScore(int[] cardPoints, int k) {
        int leftSum = 0;
        int rightSum = 0;
        for(int i=0;i<k;i++)
        leftSum+=cardPoints[i];
        int maxSum = leftSum;
        int leftIndex = k-1;
        for(int i=cardPoints.length-1;i>=cardPoints.length-k;i--)
        {
            rightSum+=cardPoints[i];
            leftSum-=cardPoints[leftIndex--];
            maxSum=Math.max(maxSum,leftSum+rightSum);
        }
        return maxSum;

    }
}
// Time complexity : O(K)
// Space complexity : O(1)

// Trigger -> Constant window size from left and right 
