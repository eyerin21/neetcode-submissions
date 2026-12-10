class Solution {
    public int removeElement(int[] nums, int val) {
        int hole = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] != val){
                nums[hole] = nums[i];
                hole++;
            }
        }
        return hole;
    }
}