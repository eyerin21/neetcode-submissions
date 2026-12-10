class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int ele = 0, cnt = 0;

        for(int num : nums){
            if(cnt == 0){
                ele = num;
                cnt++;
            }
            else if(ele == num)
                cnt++;
            else
                cnt--;
        }
        return ele;
    }
}