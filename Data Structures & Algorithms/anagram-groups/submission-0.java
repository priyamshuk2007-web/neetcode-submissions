
class Solution
{
    public List<List<String>> groupAnagrams(String[] strs) 
    {
     List<List<String>> ans= new ArrayList<>();
     boolean visited[] = new boolean[strs.length];
     for (int i = 0; i < strs.length; i++) 
     {
        if (visited[i])
            continue;
        int alphabet[] =new int[26];        
        List<String> temp = new ArrayList<>();
        temp.add(strs[i]);
        visited[i]=true;
        for(int k=0;k<strs[i].length();k++)
        {
            alphabet[strs[i].charAt(k)-'a']+=1;
        }

    for (int j = i + 1; j < strs.length; j++) 
    {
        if (visited[j])
            continue;
        int alpha2[] = new int[26];
        for(int k=0;k<strs[j].length();k++)
        {
            alpha2[strs[j].charAt(k)-'a']+=1;
        }
        if(Arrays.equals(alphabet,alpha2))
        {
            temp.add(strs[j]);
            visited[j]=true;
        }
    }
        ans.add(temp);
}
    return ans;
    }
}