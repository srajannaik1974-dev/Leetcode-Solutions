class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        Stack<Integer> st=new Stack<>();
        int[] arr=new int[n];
        for(int i=n-1;i>=0;i--){
            st.push(nums[i]);
        }
        for(int i=n-1;i>=0;i--){
        
            while(!st.isEmpty() && nums[i]>=st.peek()){
                st.pop();
            }
            if(!st.isEmpty() && nums[i]<st.peek()){
                arr[i]=st.peek();
            }
            if(st.isEmpty()){
                arr[i]=-1;
                
            }
            st.push(nums[i]);
        
        }return arr;
    }
}