class Solution 
{
    public int sumOfUnique(int[] nums) 
    {
        int s1=0;
        Set<Integer> s = new HashSet<>();
        Set<Integer> dup = new HashSet<>();

        for(int ele : nums)
        {
            if(!s.add(ele))
                dup.add(ele);
        }

        for(int ele : s)
        {
            if(!dup.contains(ele))
                s1+=ele;
        }
        
        return s1;

    }
}