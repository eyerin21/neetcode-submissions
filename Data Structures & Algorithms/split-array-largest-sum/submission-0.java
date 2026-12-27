class Solution {
    public int splitArray(int[] nums, int k) {
        int low = 0, high = 0, ans = -1;
        for(int num : nums){
            low = Math.max(num,low);
            high += num;
        }

        while(low <= high){
            int mid = low + (high-low)/2;

            if(isPossible(mid,nums,k)){
                ans = mid;
                high = mid-1;
            }
            else
                low = mid+1;
        }

        return ans;
    }

    public boolean isPossible(int mid, int[] nums, int k){
        int sum = 0, cnt = 1;
        for(int i=0; i<nums.length; i++){
            if(sum + nums[i] <= mid)
                sum += nums[i];
            else{
                cnt++;
                if(cnt > k)
                    return false;
                sum = nums[i];
            }        
        }
        return true;
    }
}