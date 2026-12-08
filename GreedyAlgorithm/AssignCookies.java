class BruteSolution {
    public int findContentChildren(int[] g, int[] s) {
        int count =0;
        Arrays.sort(g);
        Arrays.sort(s);
        boolean[] vis = new boolean [s.length];
       for(int i=0;i<g.length;i++)
       {
        for(int j=0;j<s.length;j++)
        {
            if(s[j]>=g[i] && !vis[j])
            {
                count++;
                vis[j]=true;
                break;
            }
        }
       }
       return count;
     
    }
}


// Time Complexity : O( N log N + M log M + (N*M))
// Space complexity : O(M) 



class OptimalSolution {
    public int findContentChildren(int[] g, int[] s) {
        int count =0;
        Arrays.sort(g);
        Arrays.sort(s);
        int i =0;
        int j =0;
        while(i<g.length && j<s.length)
        {
            if(g[i]<=s[j])
            {
                i++;
                j++;
            }
            else j++;
        }
       return i;
     
    }
}
// Time Complexity : O(N log N + M log M + (n+m) )
// Space Complexity : O(1)
