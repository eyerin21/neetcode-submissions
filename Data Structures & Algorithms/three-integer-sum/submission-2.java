class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Map<Integer,Integer> hm = new HashMap<>();
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;

        Arrays.sort(nums);

        for(int i=0; i<n; i++){
            int left = i+1, right = n-1;

            if(i > 0 && nums[i] == nums[i-1])
                continue;

            while(left < right){
                int sum = nums[i] + nums[left] + nums[right];

                if(sum == 0){
                
                    List<Integer> tmp = new ArrayList<>();
                    tmp.add(nums[i]);
                    tmp.add(nums[left]);
                    tmp.add(nums[right]);

                    ans.add(tmp);

                    left++;
                    right--;

                    while(left < right && nums[left] == nums[left-1])
                        left++;
                }
                else if(sum < 0){
                    left++;
                }
                else{
                    right--;
                }
            }
        }
        return ans;
    }
}
