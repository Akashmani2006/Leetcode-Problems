class Solution {
    int ans=0;
    int row,col;
    void find(int grid[][],int dp[][])
    {
        for(int c=0;c<col;c++)
        {
            if(grid[row-1][c]==1)
            {
                dp[row-1][c]=0;
            }
        }
        for(int r=row-2;r>=0;r--)
        {
            for(int c=0;c<col;c++)
            {
                if(grid[r][c]==1)
                {
                    dp[r][c]=0;
                    if(c-1>=0&&c+1<col)
                    dp[r][c]=Math.min(Math.min(dp[r+1][c-1],dp[r+1][c+1]),dp[r+1][c])+1;
                }
            }
        }
        for(int r=0;r<row;r++)
        {
            for(int c=0;c<col;c++)
            {
                if(dp[r][c]>0)
                {
                    ans+=dp[r][c];
                }
            }
        }
    }
    public int countPyramids(int[][] grid) {
        row=grid.length;
        col=grid[0].length;
        int revgrid[][]=new int[row][col];
        for(int r=row-1,rr=0;rr<row;rr++,r--)
        {
            for(int c=col-1,rc=0;rc<col;rc++,c--)
            {
                revgrid[rr][rc]=grid[r][c];
            }
        }
        int dp[][]=new int[row][col];
        int dp2[][]=new int[row][col];
        for(int i=0;i<row;i++)
        {
        Arrays.fill(dp[i],-1);
        Arrays.fill(dp2[i],-1);
        }
        find(grid,dp);
        find(revgrid,dp2);
        return ans;
    }
}