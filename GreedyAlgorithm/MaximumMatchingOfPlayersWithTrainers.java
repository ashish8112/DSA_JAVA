class Solution {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);
        int i=0;
        int j=0;
        while(i<players.length && j<trainers.length)
        {
            if(players[i]<=trainers[j])
            {
                i++;j++;
            }
            else{
                j++;
            }
        }
        return i;
    }
}
// Approach after sorting if least trainers can't fullfill need of least players it will be not useful for any another players also 
// Time complexity : O(N log N + M log M + (N+M))
// Space Complexity : O(1)
