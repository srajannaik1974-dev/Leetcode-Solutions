class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n=weights.length;
        int low=0;
        int high=0;
        int ans=0;
        for(int i=0;i<n;i++){
            low=Math.max(weights[i],low);
            high+=weights[i];
        }
        while(low<=high){
            int mid=low+(high-low)/2;
            int count=1;
            int sum=0;
            for(int i=0;i<n;i++){
             sum+=weights[i];
             if(sum>mid){
                count++;
                sum=weights[i];
             }
            }
            if(count<=days){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }

            
        }return ans;
    }
}