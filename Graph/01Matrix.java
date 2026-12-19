class Solution {
    void bfs(Queue<int []>q,boolean [][]vis,int[][]mat)
    {
        int count = 1;
        int [] deltaRow = {-1,0,1,0};
        int [] deltaCol = {0,1,0,-1};
        while(!q.isEmpty())
        {
            int size = q.size();
            for(int j=0;j<size;j++)
            {
                int row = q.peek()[0];
                int col = q.peek()[1];
                q.poll();
                for(int i=0;i<4;i++)
                {
                    int r = row+deltaRow[i];
                    int c = col + deltaCol[i];
                    if(r>=0 && r<mat.length 
                       && c >=0 && c < mat[0].length
                       && !vis[r][c]
                       && mat[r][c]==1
                    )
                    {
                        mat[r][c]=count;
                        q.offer(new int [] {r,c});
                        vis[r][c]=true;
                    }
                }
            }
            count++;
        }
    }
    public int[][] updateMatrix(int[][] mat) {
        boolean [] [] vis = new boolean [mat.length][mat[0].length];
        Queue<int [] > q = new LinkedList<>();
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat[i].length;j++)
            {
                if(mat[i][j]==0)
                {
                vis[i][j]=true;
                q.offer(new int [] {i,j});
                }
            }
        }
        bfs(q,vis,mat);
        return mat;
    }
}

// Time Complexity : O(M*N)
// Space Complexity : O(M*N)

/*
Pattern: Multi-Source BFS (distance to nearest X)

Trigger: Grid me har cell ka "nearest 0 / rotten orange / gate" se distance,
         ya "kitne time me poora fail jaayega".

Template:
    saare source cells (0) queue me daalo, vis = true
    level = 1
    while queue not empty:
        size = q.size()                      // snapshot
        repeat size times:
            cur = q.poll()
            4 directions:
                agar andar hai aur !vis:
                    dist[r][c] = level
                    vis = true; q.offer
        level++

Key Insights:
1) Har 1 se alag BFS mat chalao (O((mn)^2)). Saare sources se EK SAATH
   shuru karo, ek hi BFS O(mn) me sab ka distance de deta hai.
2) BFS level = distance, kyunki BFS pehle paas wale cells dekhta hai.
   Jis level pe pehli baar pahunche, wahi shortest distance.
3) vis queue me DAALTE waqt mark karo, nikaalte waqt nahi, warna
   ek cell kai baar queue me jaayega.
4) Same pattern: Rotting Oranges (LC 994), Walls and Gates, As Far from Land.

Complexity: Time O(m*n), Space O(m*n)
*/
