class Solution {
    public int longestConsecutive(int[] nums) {
        int max=0;
        int n=nums.length;
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }
        for(int num:set){
            
            int cnt=0;
             if(!set.contains(num-1)){
                
                while(set.contains(num++)){
                     cnt++;
                      max=Math.max(max,cnt);
                }
                
                

            }
           
        }return max;
    }
}