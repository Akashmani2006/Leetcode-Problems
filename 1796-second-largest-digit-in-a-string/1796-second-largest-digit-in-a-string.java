class Solution {
    public int secondHighest(String s) {
        int fl=-1;
        int sl=-1;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                int val=ch-'0';
                if(val>fl)
                {
                    sl=fl;
                    fl=val;
                }
                else if(val>sl&&val!=fl)
                {
                    sl=val;
                }
            }
        }
        return sl;
    }
}