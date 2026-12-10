class Solution 
{
    public int[] getSneakyNumbers(int[] nums) 
    {
        int n = nums.length;
        int i,max = Integer.MIN_VALUE;
        
        for(i=0;i<n;i++)
        {
            if(nums[i]>max)
                max = nums[i];
        }

        int f[] = new int[max+1];
        int ans[] =  new int[2];
        int c=0;

        for(i=0;i<n;i++)
        {
            f[nums[i]]++;
        }


        for(i=0;i<f.length;i++)
        {
            if(f[i]>1)
            {
                ans[c]=i;
                c++;
            }
        }

        return ans;

    }
}