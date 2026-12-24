class Solution 
{
    public int[] countOppositeParity(int[] nums) 
    {
        int n = nums.length;
        int i,j,c=0;
        int a[] = new int[n];

        for(i=0;i<n;i++)
        {
            c=0;

            boolean f1 = (nums[i]%2)==0;
            for(j=i+1;j<n;j++)
            {
                boolean f2 = (nums[j]%2)==0;

                if(f1!=f2)
                    c++;
            }

            a[i] = c;

        }

        return a;

    }
}