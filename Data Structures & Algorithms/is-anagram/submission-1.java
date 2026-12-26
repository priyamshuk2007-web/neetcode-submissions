class Solution {
    public boolean isAnagram(String s, String t) 
    {
        if(s.length()!=t.length())
        return false;
        else
        {
            HashMap<Character,Integer> map= new HashMap<>();
            for(int i=0;i<s.length();i++)
            {
                if(map.get(s.charAt(i))== null)
                {
                    map.put(s.charAt(i),1);
                }
                else
                {
                    map.put(s.charAt(i),(map.get(s.charAt(i))+1));
                }
            }
            for(int i=0;i<t.length();i++)
            {
                char c = t.charAt(i);
                if(map.get(c)==null || map.get(c)==0)
                return false;
                else if(map.get(c)==1)
                map.remove(c);
                else
                map.put(c,(map.get(c)-1));
            }
            if(map.isEmpty())
            return true;
            else
            return false;
        }
    }
}