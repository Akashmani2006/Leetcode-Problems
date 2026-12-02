class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        Unionfind uf=new Unionfind(n);
        for(List<Integer>list:pairs)
        {
            int l=list.get(0);
            int r=list.get(1);
            uf.led[uf.find(r)]=uf.find(l);
        }
        HashMap<Integer,PriorityQueue<Character>>map=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            map.computeIfAbsent(uf.find(uf.led[i]),k->new PriorityQueue<>((a,b)->a-b)).offer(s.charAt(i));
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++)
        {
            sb.append(map.get(uf.find(uf.led[i])).poll());
        }
        return sb.toString();
    }
}
class Unionfind
{
    int led[];
    Unionfind(int n)
    {
        led=new int[n];
        for(int i=0;i<n;i++)
        {
            led[i]=i;
        }
    }
    int find(int val)
    {
        if(led[val]==val)
        {
            return val;
        }
        return led[val]=find(led[val]);
    }
}