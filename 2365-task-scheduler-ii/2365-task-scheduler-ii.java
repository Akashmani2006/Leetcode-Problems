class Solution {
    public long taskSchedulerII(int[] tasks, int space) {
       long currday=0;
       int n=tasks.length;
       HashMap<Integer,Long>map=new HashMap<>();
       for(int i=0;i<n;i++)
       {
        if(!map.containsKey(tasks[i]))
        {
            currday++;
            map.put(tasks[i],currday);
        }
        else
        {
            long passed=currday-map.get(tasks[i]);
            long diff=space-passed;
            if(diff<=0)
            {
                currday++;
            }
            else
            {
                currday+=diff+1;
            }
            map.put(tasks[i],currday);
        }
       } 
          return currday;
    }
}