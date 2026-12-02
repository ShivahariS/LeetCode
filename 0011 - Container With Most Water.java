class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length-1;
        int maxArea = 0;
        while(left<right){
            int size = Math.min(height[left],height[right]);
            int vol = size*(right-left);
            maxArea = Math.max(maxArea, vol);
            while(left<right && height[right]<=size) right--;
            while(left<right && height[left]<=size)left++;
        }
        return maxArea;
    }
}
