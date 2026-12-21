class Solution {
    public int searchInsert(int[] nums, int target) {
       int pos = nums.length;
       int low = 0, high = nums.length-1;

       while(low <= high) {
            int mid = (low + high)/2;

            if(nums[mid] == target)
                return mid;

            if(nums[mid] > target){
                pos = mid;
                high = mid-1;
            }                
            else{
                low = mid+1;
            }
       }
       return pos;
    }
}