class Solution 
{
    public String removeDuplicates(String s) 
    {
        Stack<Character> stk = new Stack<>();
        int i,n = s.length();

        for(i=0;i<n;i++)
        {
            char ch = s.charAt(i);

            if(!stk.isEmpty())
            {
                if(ch==stk.peek())
                    stk.pop();

                else
                    stk.push(ch);
            }

            else
                stk.push(ch);
        }

        StringBuilder sb = new StringBuilder();

        while(!stk.isEmpty())
        {
            sb.append(stk.pop());
        }

        String ans = sb.reverse().toString();
        return ans;

    }
}