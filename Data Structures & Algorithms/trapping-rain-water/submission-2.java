class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int leftMax = height[0], rightMax = height[n-1];
        int total = 0, left = 0, right = n-1;

        while(left < right){
            if(leftMax < rightMax){
                left++;
                leftMax = Math.max(leftMax, height[left]);
                total += leftMax - height[left];
            }
            else{
                right--;
                rightMax = Math.max(rightMax,height[right]);
                total +=  rightMax - height[right];
            }
        }
        return total;
    }
}
