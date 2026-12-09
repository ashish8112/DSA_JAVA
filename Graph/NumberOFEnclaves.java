class Solution {
    public int bfs (int [][] grid,boolean [][] vis,int i,int j, int enclave)
    {
        Queue<int [] >q = new LinkedList<>();
        q.offer(new int [] {i,j});
        boolean check = false;
        int count =1; 
        while(!q.isEmpty())
        {
            int row = q.peek()[0];
            int col = q.peek()[1];
            vis[row][col]=true;
            q.poll();
            if(row==0 || row == grid.length-1 || col == 0 || col== grid[row].length-1)
            check = true;
            int [] deltaRow = {-1,0,1,0};
            int [] deltaCol = {0,1,0,-1};
            for(int k=0;k<4;k++)
            {
                int nrow = row+deltaRow[k];
                int ncol = col+deltaCol[k];
                if(nrow>=0 && nrow < grid.length 
                    && ncol>=0 && ncol < grid[row].length
                    && grid[nrow][ncol]==1 
                    && !vis[nrow][ncol]
                    )
                    {
                        q.offer(new int [] {nrow,ncol});
                        vis[nrow][ncol]=true;
                        count++;
                    }
            }
        }
        if(check)
        return count;
        return 0;
    }
    public int numEnclaves(int[][] grid) {
        boolean [] [] vis = new boolean [grid.length][grid[0].length];
        int count = 0;
        int enclave = 0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[i].length;j++)
            {
                if(grid[i][j]==1)
                count++;
                if(grid[i][j]==1 && 
                   !vis[i][j] 
                )
                 enclave+=bfs(grid,vis,i,j,enclave);
            }
        }
        return count-enclave;
    }
}
// Time Complexity : O(M*N) 
// Space Complexity : O(M*N)
