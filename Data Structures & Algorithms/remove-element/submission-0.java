class Solution {
    public int removeElement(int[] nums, int val) {
        int hole = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] != val){
                int tmp = nums[hole];
                nums[hole] = nums[i];
                nums[i] = tmp;
                hole++;
            }
        }
        return hole;
    }
}