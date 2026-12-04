class Solution 
{
    public int countKDifference(int[] nums, int k) 
    {
        int i,j,c=0,n=nums.length;

        for(i=0;i<n-1;i++)
        {
            for(j=i+1;j<n;j++)
            {
                int diff = Math.abs(nums[i]-nums[j]);
                if(diff==k)
                    c++;
            }
        }

        return c;

    }
}