class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int maxarea=0;
        int i=0;
        int j=n-1;
        while(i<j){
            
            int len=Math.min(height[i],height[j]);
            int width=j-i;
            int area=len*width;
            maxarea=Math.max(area,maxarea);
            if(height[i]<=height[j]){
                i++;
            }else{
                j--;
            }
        }return maxarea;
    }
}