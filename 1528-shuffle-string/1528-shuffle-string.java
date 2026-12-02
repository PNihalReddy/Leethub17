class Solution 
{
    public String restoreString(String s, int[] indices) 
    {
        int n = s.length();
        char t[] = new char[n];
        
        for(int i=0;i<n;i++)
        {
            char ch = s.charAt(i);
            t[indices[i]] = ch;
        }

        String ans = new String(t);
        return ans;
        
    }
}