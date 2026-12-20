class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int floodValue = image[sr][sc];
        if(floodValue==color)
        return image;
        image[sr][sc] = color;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[] { sr, sc });
        while (!q.isEmpty()) {
            int row = q.peek()[0];
            int col = q.peek()[1];
            q.poll();
            int[] deltaRow = { -1, 0, 0, 1 };
            int[] deltaCol = { 0, -1, 1, 0 };
            for (int i = 0; i < 4; i++) {
                int neighborRow = row + deltaRow[i];
                int neighborCol = col + deltaCol[i];
                if (neighborRow >= 0 && neighborRow < image.length
                        && neighborCol >= 0 && neighborCol < image[0].length
                        && image[neighborRow][neighborCol] == floodValue) {
                    q.offer(new int[] { neighborRow, neighborCol });
                    image[neighborRow][neighborCol] = color;
                }

            }
        }
        return image;
    }
}

// Time complexity : O(M*N) 
// Space complexity : O(M*N)
