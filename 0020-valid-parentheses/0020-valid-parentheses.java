class Solution 
{
    public boolean isValid(String s) 
    {
        Stack<Character> stk = new Stack<>();
        int i,n=s.length();

        for(i=0;i<n;i++)
        {
            char ch = s.charAt(i);

            if(ch=='(' || ch=='{' || ch=='[')
                stk.push(ch);
            
            else
            {
                if(stk.isEmpty())
                    return false;

                char top = stk.pop();

                if((ch==']' && top!='[') || (ch=='}' && top!='{') || (ch==')' && top!='('))
                    return false;
            }
        }

        boolean ans = stk.isEmpty();
        return ans;

    }
}