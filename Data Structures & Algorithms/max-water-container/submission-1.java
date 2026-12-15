class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int maxArea = Integer.MIN_VALUE;

        int left = 0, right = n-1;

        while(left < right){
            int currArea = Math.min(heights[left],heights[right]) * (right-left);
            
            if(heights[left] < heights[right])
                left++;
            else    
                right--;

            maxArea = Math.max(maxArea,currArea);
        }
        return maxArea;
    }
}
