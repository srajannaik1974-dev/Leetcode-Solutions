class Solution {
    public String removeKdigits(String num, int k) {
        int n=num.length();
        Stack<Character> st=new Stack<>();
        if(k==n) return "0";
        int i=0;
        
       while(i<n){
         while(!st.isEmpty() && k>0 && st.peek()>num.charAt(i)){
            st.pop();
            k--;
         }
         st.push(num.charAt(i));
         i++;
       }
       while(k>0){
        st.pop();
        k--;
       }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        sb.reverse();
        i=0;
        
        
       while(i<sb.length() && sb.charAt(i)==('0') ){
            i++;
        }
        if(i==sb.length())
        return "0";
        
        
        
    
            
        return sb.substring(i);
    }
    }
