class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();

        for(int i=0; i<n-3; i++){
            if(i>0 && nums[i] == nums[i-1])
                continue;
            for(int j=i+1; j<n-2; j++){
                if(j > i+1 && nums[j] == nums[j-1])
                    continue;

                int left = j+1, right = n-1;

                while(left < right){
                    long sum = (long) nums[left] + nums[right] + nums[j] + nums[i];
                    
                    if(sum == target){
                        List<Integer> tmp = new ArrayList<>();
                        tmp.add(nums[left]);
                        tmp.add(nums[right]);
                        tmp.add(nums[j]);
                        tmp.add(nums[i]);

                        ans.add(tmp);

                        left++;
                        right--;

                        while(left < right && nums[left] == nums[left-1])
                            left++;
                        
                        while(left < right && nums[right] == nums[right+1])
                            right--;
                    }
                    else if(sum < target){
                        left++;
                    }
                    else{
                        right--;
                    }
                }
            }
        }
        return ans;
    }
}