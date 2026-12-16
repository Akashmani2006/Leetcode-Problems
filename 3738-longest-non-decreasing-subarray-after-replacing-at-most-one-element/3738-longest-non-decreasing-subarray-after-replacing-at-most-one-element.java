class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        if(n==1)
        {
            return 1;
        }
        int prefix[]=new int[n];
        prefix[0]=1;
        for(int i=1;i<n;i++)
        {
           if(nums[i-1]<=nums[i])
           {
            prefix[i]=prefix[i-1]+1;
           }
           else
           {
            prefix[i]=1;
           }
        }
        int suffix[]=new int[n];
        suffix[n-1]=1;
        for(int i=n-2;i>=0;i--)
        {
            if(nums[i]<=nums[i+1])
            {
                suffix[i]=suffix[i+1]+1;

            }
            else
            {
                suffix[i]=1;
            }
        }
        int ans=-1;
        for(int i=0;i<n;i++)
        {
            ans=Math.max(ans,prefix[i]);
            ans=Math.max(ans,suffix[i]);
        }
        ans=Math.max(ans,suffix[1]+1);
        for(int i=1;i<n-1;i++)
        {
            if(nums[i-1]<=nums[i+1])
            {
                ans=Math.max(ans,prefix[i-1]+suffix[i+1]+1);
            }
            else
            {
                ans=Math.max(Math.max(ans,prefix[i-1]+1),suffix[i+1]+1);
            }
        }
        ans=Math.max(ans,prefix[n-2]+1);
        return ans;
    }
}