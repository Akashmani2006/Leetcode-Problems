class Solution {
    public int findCenter(int[][] edges) {
       int n=edges.length;
       int freq[]=new int[n+2];
       for(int i[]:edges)
       {
        freq[i[0]]++;
        freq[i[1]]++;
       }
       for(int i=0;i<=n+1;i++)
       {
        if(freq[i]==n)
        {
            return i;
        }
       }
       System.out.println(Arrays.toString(freq)); 
       return 1;
}
}