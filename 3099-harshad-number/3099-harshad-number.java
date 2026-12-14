class Solution 
{
    public int sumOfTheDigitsOfHarshadNumber(int x) 
    {
        int temp=x,s1=0;

        while(temp>0)
        {
            int r = temp%10;
            s1+=r;
            temp/=10;
        }

        boolean f = (x%s1)==0;

        if(f)
            return s1;

        else
            return -1;
            
    }
}