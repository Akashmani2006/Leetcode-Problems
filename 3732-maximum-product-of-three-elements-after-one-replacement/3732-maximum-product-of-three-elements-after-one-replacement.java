class Solution {
    public long maxProduct(int[] arr) {
        int n=arr.length;
        Long nums[]=new Long[n];
        for(int i=0;i<n;i++){
            nums[i]=(long)arr[i];
        }
        Arrays.sort(nums,(a,b)->Long.compare(Math.abs(a),Math.abs(b)));
        long val=nums[n-1]*nums[n-2];
        if(val<0)
        {
            return val*(-100000);
        }
        return val*100000;
    }
}