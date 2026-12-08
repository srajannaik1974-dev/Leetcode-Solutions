class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='('){
                st.push(')');

            }else if(ch=='['){
                st.push(']');
            }else if (ch=='{'){
                st.push('}');
            }else {
                if( !st.isEmpty() && st.peek()==s.charAt(i)){
                    st.pop();
                }else{
                    return false;
                }
                
            }
        }return st.isEmpty();
    }
}