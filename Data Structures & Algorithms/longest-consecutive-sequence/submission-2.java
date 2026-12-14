class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> hs = new HashSet<>();
        for(int num : nums)
            hs.add(num);

        int maxCnt = 0;
        for(int num : nums){
            if(!hs.contains(num-1)){
                int n = num;
                int cnt = 1;
                while(hs.contains(n+1)){
                    cnt++;
                    n = n+1;
                }
                maxCnt = Math.max(maxCnt,cnt);
            }
        }

        return maxCnt;
    }
}
