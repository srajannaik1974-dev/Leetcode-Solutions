class Solution {
    public int numRescueBoats(int[] nums, int limit) {
        int n=nums.length;
        Arrays.sort(nums);
        int i=0;
        int j=n-1;
        int count=0;
        int sum=0;
        while(i<=j){
            sum=0;
             sum=nums[j];
            if(sum<limit){
                sum=sum+nums[i];
                if(sum<=limit){
                    i++;
                }
                
                
                
            }
            count++;
            j--;
            
            }return count;

        }
    }
