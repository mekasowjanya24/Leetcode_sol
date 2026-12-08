class Solution {
    public boolean checkValidString(String s) {
      /*  return valid(s,0,0);
    }
    public boolean valid(String s,int c,int ind){
        if(ind==s.length() &&c==0)return true;
        if(ind==s.length() && c!=0)return false;
        if(c<0)return false;
        if(s.charAt(ind)=='(')
        return valid(s,c+1,ind+1);
        else if(s.charAt(ind)==')')
        return valid(s,c-1,ind+1);
        else
        return ( valid(s,c+1,ind+1)|| valid(s,c-1,ind+1)|| valid(s,c,ind+1));
    }*///tle
    Stack<Integer>op=new Stack<>();
    Stack<Integer>sa=new Stack<>();
    for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(ch=='(')
        op.push(i);
        else if(ch=='*')
        sa.push(i);
        else
        {
            if(!op.empty())
            op.pop();
            else if(!sa.empty())
            sa.pop();
            else
            return false;
        }
    }
    while(!op.empty()){
        if(sa.empty())return false;
        if(op.peek()<sa.peek()){
            op.pop();
            sa.pop();
        }
        else
        return false;
    }
    return true;
    }

}