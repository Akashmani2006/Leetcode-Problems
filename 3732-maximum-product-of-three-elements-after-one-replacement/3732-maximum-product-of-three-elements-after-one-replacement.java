class Solution {
    public long maxProduct(int[] arr) {
        int n=arr.length;
        Integer nums[]=new Integer[n];
        for(int i=0;i<n;i++){
            nums[i]=arr[i];
        }
        Arrays.sort(nums,(a,b)->Math.abs(a)-Math.abs(b));
        long val=(long)nums[n-1]*nums[n-2];
        if(val<0)
        {
            return val*(-100000);
        }
        return val*100000;
    }
}