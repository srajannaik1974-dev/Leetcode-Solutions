class Solution {
    public String kthLargestNumber(String[] nums, int k) {
        int n=nums.length;
        PriorityQueue<String> pq=new PriorityQueue<>(
            (a,b)->{
                if(a.length()!=b.length()){
                    return Integer.compare(a.length(),b.length());
            }else{
                    return a.compareTo(b);
            }
            }
        );
        for(int i=0;i<n;i++){
            pq.add(nums[i]);
            if(pq.size()>k){
                pq.poll();
            }
        }
        return pq.poll();

    }
}