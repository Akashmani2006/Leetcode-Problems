class Solution {
    int diff[][]={{0,1},{0,-1},{1,0},{-1,0}};
    boolean vis[][];
    int row;
    int col;
    private void find(int land[][],int cord[],int r,int c)
    {
        cord[0]=Math.min(cord[0],r);
        cord[1]=Math.min(cord[1],c);
        cord[2]=Math.max(cord[2],r);
        cord[3]=Math.max(cord[3],c);
        vis[r][c]=true;
        for(int d[]:diff)
        {
            int nr=r+d[0];
            int nc=c+d[1];
            if(nr>=0&&nr<row&&nc>=0&&nc<col&&!vis[nr][nc]&&land[nr][nc]==1)
            {
                find(land,cord,nr,nc);
            }
        }
    }
    public int[][] findFarmland(int[][] land) {
        row=land.length;
        col=land[0].length;
        vis=new boolean[row][col];
        List<int[]>list=new ArrayList<>();
        for(int r=0;r<row;r++)
        {
            for(int c=0;c<col;c++)
            {
                if(land[r][c]==1&&!vis[r][c])
                {
                    int cord[]={r,c,r,c};
                    find(land,cord,r,c);
                    list.add(cord);
                }
            }
        }
        int ans[][]=new int[list.size()][];
        for(int i=0;i<list.size();i++)
        {
            ans[i]=list.get(i);
        }
        return ans;
        
    }
}