class Solution 
{
    public int duplicateNumbersXOR(int[] nums) 
    {
        int n = nums.length;
        int i;
        int f[] = new int[51];

        for(i=0;i<n;i++)
        {
            f[nums[i]]++;
        }

        int ans=0;

        for(i=0;i<f.length;i++)
        {
            if(f[i]==2)
                ans^=i;
        }

        return ans;

    }
}