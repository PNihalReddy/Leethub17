class Solution 
{
    public String toLowerCase(String s) 
    {
        char cha[] = s.toCharArray();
        int i;

        for(i=0;i<cha.length;i++)
        {
            char ch = cha[i];

            if(ch>=65 && ch<=90)
                cha[i] = (char) (ch + 32);
        }

        String ans = new String(cha);
        return ans;

    }
}