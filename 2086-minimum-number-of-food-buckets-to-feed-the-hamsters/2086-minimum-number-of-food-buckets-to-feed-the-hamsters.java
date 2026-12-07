class Solution {
    public int minimumBuckets(String s) {
    HashMap<Integer,List<Integer>>map=new HashMap<>();
    int ham=0;
    for(int i=0;i<s.length();i++)
    {
        if(s.charAt(i)=='H')
        {
            ham++;
            if(i-1>=0&&s.charAt(i-1)=='.')
            {
                map.computeIfAbsent(i-1,k->new ArrayList<>()).add(i);
            }
            if(i+1<s.length()&&s.charAt(i+1)=='.')
            {
                map.computeIfAbsent(i+1,k->new ArrayList<>()).add(i);
            }
        }
    }
    PriorityQueue<Map.Entry<Integer,List<Integer>>>queue=new PriorityQueue<>((a,b)->{
        if(a.getValue().size()!=b.getValue().size())
        {
            return b.getValue().size()-a.getValue().size();
        }
        return a.getKey()-b.getKey();
    });
    for(Map.Entry pair:map.entrySet())
    {
        queue.offer(pair);
    }
    HashSet<Integer>set=new HashSet<>();
    int ans=0;
    while(!queue.isEmpty())
    {
        Map.Entry<Integer,List<Integer>> pair=queue.poll();
        boolean flg=true;
        int len=pair.getValue().size();
        pair.getValue().removeIf(n->set.contains(n));
        if(pair.getValue().size()==len)
        {
            ans++;
            set.addAll(pair.getValue());
        }
        else if(pair.getValue().size()>0)
        {
            queue.offer(pair);
        }
    }
    if(set.size()!=ham)
    return -1;
    return ans;
    }
}