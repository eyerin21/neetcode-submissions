class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashSet<Integer> hs = new HashSet<>();
        int left = 0, n = nums.length, right = 0;

        while(right < n){
            if(right - left > k){
                hs.remove(nums[left]);
                left++;
            }
            if(hs.contains(nums[right])){
                return true;
            }

            hs.add(nums[right]);
            right++;
        }
        return false;
    }
}