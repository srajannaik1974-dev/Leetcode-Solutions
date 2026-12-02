class Solution {
    public int trap(int[] height) {
       int n=height.length;
       int trap=0;
       int leftmax=0;
       int rightmax=0;
       int left=0;
       int right=n-1;
       while(left<right){
        if(height[left]<height[right]){
            leftmax=Math.max(leftmax,height[left]);
            trap+=leftmax-height[left];
            left++;
        }else{
            rightmax=Math.max(rightmax,height[right]);
            trap+=rightmax-height[right];
            right--;
        }
       }return trap;
    }
}