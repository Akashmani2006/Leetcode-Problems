class Solution {
    public String resultingString(String s) {
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            int val=s.charAt(i)-'a';
            if(st.isEmpty())
            {
                st.push(val);
            }
            else
            {
                int diff=Math.abs(st.peek()-val);
                if(diff==25||diff==1)
                {
                    st.pop();
                }
                else
                {
                    st.push(val);
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty())
        {
            sb.append((char)(st.pop()+'a'));
        }
        return sb.reverse().toString();
    }
}