class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int left = 0, right = n-1;
        int mid = 0;

        while(mid <= right){
            if(nums[mid] == 0){
                int tmp = nums[mid];
                nums[mid] = nums[left];
                nums[left] = tmp;
                left++;
                mid++;
            }
            else if(nums[mid] == 2){
                int tmp = nums[mid];
                nums[mid] = nums[right];
                nums[right] = tmp;
                right--;
            }
            else{
                mid++;
            }
        }
    }
}