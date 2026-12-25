class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
     int freq[]=new int[26];
     int count=0;
     for(int i=0;i<n;i++)
     {

        freq[s.charAt(i)-'a']++;
        if(freq[s.charAt(i)-'a']==1)
        {
            count++;
        }
     }
     if(count<=k)
     {
        return 0;
     }
     Arrays.sort(freq);
     int i=0;
     while(freq[i]==0)
     {
        i++;
     }
     int ans=0;
     for(int j=0;j<count-k;j++)
     {
        ans+=freq[i+j];
     }
     return ans;
    }
}