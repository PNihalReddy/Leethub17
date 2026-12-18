class Solution 
{
    public int totalMoney(int n) 
    {
        int s1=0,c=1,org=1;

        for(int d=1;d<=n;d++)
        {
            s1+=c;

            if(d%7==0)
            {
                org++;
                c=org;
            }
            else
                c++;
        }

        return s1;

    }
}