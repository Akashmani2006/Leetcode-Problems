class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        int prefix[]=new int[n];
        int suffix[]=new int[n];
        prefix[0]=1;
        prefix[1]=2;
        int ans=3;
        for(int i=2;i<n;i++)
        {
            if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2])
            {
                prefix[i]=prefix[i-1]+1;
            }
            else
            {
                prefix[i]=2;
            }
        }
        suffix[n-1]=1;
        suffix[n-2]=2;
        for(int i=n-3;i>=0;i--)
        {
            if(nums[i]-nums[i+1]==nums[i+1]-nums[i+2])
            {
                suffix[i]=suffix[i+1]+1;
            }
            else
            {
                suffix[i]=2;
            }
        }
        ans=Math.max(ans,suffix[1]+1);
        if(((float)nums[0]-nums[2])/2==nums[2]-nums[3])
        {
            ans=Math.max(ans,prefix[0]+suffix[2]+1);
        }
        ans=Math.max(ans,Math.max(prefix[0]+1,suffix[2]+1));
        for(int i=2;i<n-2;i++)
        {
            float leftdiff=nums[i-2]-nums[i-1];
            float rightdiff=nums[i+1]-nums[i+2];
            float middiff=((float)nums[i-1]-nums[i+1])/2;
            if(middiff==leftdiff&&middiff==rightdiff)
            {
                ans=Math.max(ans,prefix[i-1]+suffix[i+1]+1);
            }
            if(middiff==leftdiff)
            {
                ans=Math.max(ans,prefix[i-1]+2);
            }
            if(middiff==rightdiff)
            {
                ans=Math.max(ans,suffix[i+1]+2);
            }
            ans=Math.max(ans,Math.max(prefix[i-1]+1,suffix[i+1]+1));
        }
        if(((float)nums[n-3]-nums[n-1])/2==nums[n-4]-nums[n-3])
        {
            ans=Math.max(ans,prefix[n-3]+suffix[n-1]+1);
        }
        ans=Math.max(ans,Math.max(prefix[n-3]+1,suffix[n-1]+1));
        ans=Math.max(ans,prefix[n-2]+1);
        return ans;
        
    }
}