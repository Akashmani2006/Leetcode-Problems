class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int left[]=new int[n];
        int right[]=new int[n];
        int lp=0,rp=0;
        for(int i=0;i<n;i++)
        {
            if(lights[i]>0)
            {
                left[i]=1;
            }
            if(lp>0)
            {
                left[i]=1;
                lp--;   
            }
            lp=Math.max(lp,lights[i]);
        }
        for(int i=n-1;i>=0;i--)
        {
            if(lights[i]>0){
                right[i]=1;
            }
            if(rp>0)
            {
                right[i]=1;
                rp--;
            }
            rp=Math.max(rp,lights[i]);
        }
        int ans=0;
        for(int i=0;i<n;i++)
        {
            if((left[i]==0&&right[i]==0))
            {
                int lc=0;
                while(i<n&&left[i]==0&&right[i]==0)
                {
                    lc++;
                    if(lc==3)
                    {
                        lc=0;
                        ans++;
                    }
                    i++;
                }
              if(lc>0)
              {
               ans++;
               }              
            }
        }

        return ans;
    }
}