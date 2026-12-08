class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long arr[]=new long[n];
        arr[0]=nums[0];
        for(int i=0;i<n-1;i++)
        {
           arr[i+1]=arr[i]+nums[i+1];
        }
        long ans=Long.MAX_VALUE;
        int idx=-1;;
        for(int i=0;i<n;i++)
        {
           long diff=Math.abs((arr[i]/(i+1))-((arr[n-1]-arr[i])/((n-i-1)==0?1:(n-i-1))));
           if(diff<ans)
           {
            ans=diff;
            idx=i;
           }
        }
        return idx;
    }
}