class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m=s.length();
        int n=t.length();
        if(m>n)
        {
            return false;
        }
        int prefix[]=new int[m+1];
        int suffix[]=new int[m+1];
        int j=0;
        prefix[0]=-1;
        for(int i=1;i<m;i++)
        {
            while(j<n&&s.charAt(i-1)!=t.charAt(j))
            {
                j++;
            }
            if(j<n)
            {
                prefix[i]=j;
                j++;
            }
            else
            {
                prefix[i]=-1;
            }

        }
        j=n-1;
        suffix[m]=n;
        for(int i=m-1;i>=0;i--)
        {
            while(j>=0&&s.charAt(i)!=t.charAt(j))
            {
                j--;
            }
            if(j>=0)
            {
                suffix[i]=j;
                j--;
            }
            else
            {
                suffix[i]=-1;
            }
        }
        System.out.println(Arrays.toString(prefix));
        System.out.println(Arrays.toString(suffix));
        for(int i=0;i<m;i++)
        {
            int prev=prefix[i];
            int next=suffix[i+1];
            if(i!=0&&(prev==-1))
            {
                continue;
            }
            if(next==-1)
            {
                continue;
            }
            if(next-prev>=2)
            {
                return true;
            }
        }
        return false;
    }
}