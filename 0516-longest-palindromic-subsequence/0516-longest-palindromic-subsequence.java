class Solution 
{
    public int longestPalindromeSubseq(String s) 
    {
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        String s2 = sb.toString();

        int n1 = s.length(),n2 = s2.length();
        int dp[][] = new int[n1+1][n2+1];
        int i,j;

        for(i=n1-1;i>=0;i--)
        {
            for(j=n2-1;j>=0;j--)
            {
                if(s.charAt(i)==s2.charAt(j))
                    dp[i][j] = 1+dp[i+1][j+1];

                else
                    dp[i][j] = Math.max(dp[i+1][j],dp[i][j+1]);
            }
        }    

        return dp[0][0];

    }
}