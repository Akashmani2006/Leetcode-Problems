class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            map.put(nums[i],i);
        }
        for(int op[]:operations)
        {
            int oldval=op[0];
            int newval=op[1];
            nums[map.get(oldval)]=newval;
            map.put(newval,map.get(oldval));
            map.remove(oldval);
        }
        return nums;
    }
}