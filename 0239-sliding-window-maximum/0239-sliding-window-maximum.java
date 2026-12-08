class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        TreeSet<Integer>set=new TreeSet<>();
        List<Integer>list=new ArrayList<>();
        for(int i=0;i<k;i++)
        {
            set.add(nums[i]);
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        list.add(set.last());
        for(int l=0,r=k;r<n;r++,l++)
        {
            map.put(nums[l],map.get(nums[l])-1);
            if(map.get(nums[l])==0)
            {
                set.remove(nums[l]);
            }
            map.put(nums[r],map.getOrDefault(nums[r],0)+1);
            set.add(nums[r]);
            list.add(set.last());
        }
        int s=list.size();
        int ans[]=new int[s];
        for(int i=0;i<s;i++)
        {
            ans[i]=list.get(i);
        }
        return ans;
    }
}