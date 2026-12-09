class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n1=s.length();
        int n2=sub.length();
        System.out.println(n1);
        System.out.println(n2);
        HashMap<Character,HashSet<Character>>map=new HashMap<>();
        for(int i=0;i<n2;i++)
        {
            map.put(sub.charAt(i),new HashSet<>());
        }
        for(char[] ch:mappings){
            map.computeIfAbsent(ch[0],k->new HashSet<>()).add(ch[1]);
        }
        for(int i=0;i<=n1-n2;i++)
        {
            char str[]=s.substring(i,i+n2).toCharArray();
            boolean flg=true;
            for(int j=0;j<n2;j++)
            {
                if(str[j]!=sub.charAt(j)&&!map.get(sub.charAt(j)).contains(str[j]))
                {
                    flg=false;
                    break;
                }
            }

            if(flg)
            {
                return true;
            }
        }
        System.out.println(map);
        
        return false;
    }
}
   