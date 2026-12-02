class ShortestPathBinary{
    public int shortestPathBinaryMatrix(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if(m==1 && n==1 && grid[m-1][n-1]==0)return 1;
        int dir[][] = {{1,0},{-1,0},{0,-1},{0,1},{1,1},{-1,-1},{1,-1},{-1,1}};
        Queue<int[]> queue = new LinkedList<>();
        boolean vis[][] = new boolean[m][n];
        if(grid[0][0]==0)
        {
            vis[0][0]=true;
            queue.add(new int[]{0,0,1});
        }
        int res = Integer.MAX_VALUE;
        while(!queue.isEmpty())
        {
            int arr[] = queue.poll();
            int r = arr[0];
            int c = arr[1];
            int count = arr[2];
            for(int d[] : dir)
            {
                int nr = r + d[0];
                int nc = c + d[1];
                if(nr == m-1 && nc == n-1)
                {
                    if(grid[nr][nc]==1)return -1;
                    res = Math.min(res,count+1);
                    break;
                }
                if(nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc]==0 && !vis[nr][nc])
                {
                    queue.add(new int[]{nr,nc,count+1});
                    vis[nr][nc]=true;
                }
            }
        }
        if(res == Integer.MAX_VALUE)return -1;
        return res;
    }
}