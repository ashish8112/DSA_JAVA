class Solution {
    public void bfs(boolean [][] vis , char[][]board,int row,int col)
    {
        Queue<int [] > q = new LinkedList<>();
        q.offer(new int [] {row,col});
        int [] deltaRow = {-1,0,1,0};
        int [] deltaCol = {0,1,0,-1};
        while(!q.isEmpty())
        {
            int r = q.peek()[0];
            int c = q.peek()[1];
            q.poll();
            for(int i=0;i<4;i++)
            {
                int nrow = r+deltaRow[i];
                int ncol = c+deltaCol[i];
                if(   nrow >= 0 && nrow < board.length 
                   && ncol >= 0 && ncol < board[0].length
                   && board[nrow][ncol] == 'O'
                   && !vis[nrow][ncol])
                   {
                    q.offer(new int [] {nrow,ncol});
                    vis[nrow][ncol]=true;
                   }
            }
        }
    }
    public void solve(char[][] board) {
        boolean [][] vis = new boolean [board.length][board[0].length];
        for(int i=0;i<board[0].length;i++)
        {
            if(board[0][i] == 'O' && !vis[0][i]) // top left to right 
            {
            vis[0][i]=true;
            bfs(vis,board,0,i);
            }
            if(board[board.length-1][i]=='O' && !vis[board.length-1][i]) //bottom left to right
            {
                vis[board.length-1][i]=true;
                bfs(vis,board,board.length-1,i);
            }
        }
        for(int i=1;i<board.length-1;i++)
        {
            if(board[i][0] =='O' && !vis[i][0])// left top to bottom 
            {
                vis[i][0]=true;
                bfs(vis,board,i,0);
            }
            if(board[i][board[0].length-1]=='O' && !vis[i][board[0].length-1]) // right top to bottom 
            {
                vis[i][board[0].length-1]=true;
                bfs(vis,board,i,board[0].length-1);
            }
        }
        for(int i=0;i<board.length;i++)
        {
            for(int j=0;j<board[i].length;j++)
            {
                if(board[i][j]=='O' && !vis[i][j])
                {
                    board[i][j]='X';
                    vis[i][j]=true;
                }
            }
        }
    }
}
