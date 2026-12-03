class Solution {
    public int calPoints(String[] op) {
        Stack<Integer> st=new Stack();
        int n=op.length;
        int sum=0;
        for(int i=0;i<n;i++ ){
            if(op[i].equals("+")){
                int f=st.pop();
                int s=st.peek();
                int curr=f+s;
                sum+=curr;
                st.push(f);
                st.push(curr);
            }else if(op[i].equals("D")){
                int curr=st.peek()*2;
                sum+=curr;
                st.push(curr);
            }else if(op[i].equals("C")){
                sum-=st.peek();
                st.pop();
            }else{
                st.push(Integer.parseInt(op[i]));
                sum+=st.peek();
            }
        }return sum;
    }
}