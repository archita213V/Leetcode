class Solution {
    public boolean isValid(String s) {
        Stack<Character>st=new Stack<>();
            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);
                if(st.isEmpty() || ch=='(' || ch=='[' || ch=='{'){
                    st.push(ch);
                    continue;
                }
                if(ch==')'){
                    if(!st.isEmpty() && st.peek()=='('){
                        st.pop();
                    }
                    else{
                        return false;
                    }
                }
                else if(ch=='}'){
                    if(!st.isEmpty() && st.peek()=='{'){
                        st.pop();
                    }
                    else{
                        return false;
                    }
                }
                else if(ch==']'){
                    if(!st.isEmpty() && st.peek()=='['){
                        st.pop();
                    }
                    else{
                        return false;
                    }
                }
            }
            return st.isEmpty();
    }
}