class Solution {
    public int findMin(int[] nums) {
        int low = 0, high = nums.length-1;
        int ans = nums[0];

        while(low <= high){
            int mid = (low+high)/2;

            if(nums[low] <= nums[high]){
                ans = Math.min(ans,nums[low]);
                break;
            }

            ans = Math.min(nums[mid],ans);
            if(nums[mid] >= nums[low]){
                low = mid + 1;
            }
            else{
                high = mid-1;
            }
        }
        return ans;
    }
}
