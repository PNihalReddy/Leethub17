class Solution 
{
    public int minimumSum(int num) 
    {
        int a[] = new int[4];
        int i,j;

        for(i=0;i<4;i++)
        {
            a[i] = num%10;
            num/=10;
        }

        for(i=0;i<4;i++)
        {
            for(j=i+1;j<4;j++)
            {
                if(a[i]>a[j])
                {
                    int t = a[i];
                    a[i] = a[j];
                    a[j] = t;
                }
            }
        }

        int ans = (a[0]*10+a[2])+(a[1]*10+a[3]);
        return ans;

    }
}