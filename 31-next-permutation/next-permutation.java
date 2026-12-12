class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        
        int i=0;
        for( i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                
                break;
            }
        }
        
        int j=0;
        if(i>=0){
        for( j=n-1;j>i;j--){
            if(nums[j]>nums[i]){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                break;
            }
        }
        }
        i=i+1;
        int k=n-1;
        while(i<k){
            int temp=nums[i];
            nums[i]=nums[k];
            nums[k]=temp;
            i++;
            k--;
        }
    }
}