class pathmaximumProbablity {
    public int networkDelayTime(int[][] times, int n, int k) {
        int arr[][] = new int[n][n];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i==j)arr[i][j]=0;
                else arr[i][j]=(int)1e5;
            }
        }
        for(int a[] : times)
            arr[a[0]-1][a[1]-1]=a[2];
        for(int x=0;x<n;x++)
        {
            for(int i=0;i<n;i++)
            {
                for(int j=0;j<n;j++)
                {
                    arr[i][j]= Math.min(arr[i][j],arr[i][x]+arr[x][j]);
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(arr[i][j]==(int)1e5)arr[i][j]=-1;
            }
        }
        int res = 0;
        for(int j=0;j<n;j++)
        {
            if(arr[k-1][j]==-1)return -1;
            res = Math.max(res,arr[k-1][j]);
        }
        return res;
    }
}