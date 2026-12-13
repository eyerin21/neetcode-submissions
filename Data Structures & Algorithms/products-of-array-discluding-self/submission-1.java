class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] output = new int[n];

        int left = 1;
        for(int i=0; i<n; i++){
            output[i] = left;
            left *= nums[i];
        }

        left = 1;
        for(int i=n-1; i>=0; i--){
            output[i] *= left;
            left *= nums[i];
        }

        return output;
    }
}  
