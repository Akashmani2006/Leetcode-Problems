class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
      int n=nums.length;
      long ps[]=new long[n+1];
      long pc[]=new long[n+1];
      for(int i=0;i<n;i++)
      {
        ps[i+1]=ps[i]+nums[i];
        pc[i+1]=pc[i]+cost[i];
      }
      long ans[]=new long[n+1];
      Arrays.fill(ans,Long.MAX_VALUE);
      ans[0]=0;
      for(int i=1;i<=n;i++)
      {
        for(int j=0;j<i;j++)
        {
            long prefixsum=ps[i];
            long sacost=pc[i]-pc[j];
            long ptcost=(long)k*(pc[n]-pc[j]);
            long tot=(prefixsum*sacost+ptcost)+ans[j];
            ans[i]=Math.min(ans[i],tot);
        }
      }
      return ans[n];

    }
}