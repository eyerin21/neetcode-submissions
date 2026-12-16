class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer,List<Integer>> hm = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            if(hm.containsKey(nums[i])){
                List<Integer> ls = hm.get(nums[i]);
                int idx = ls.get(ls.size()-1);

                if(Math.abs(idx-i) <= k)
                    return true;
            }

            List<Integer> ls = hm.getOrDefault(nums[i],new ArrayList<>());
            ls.add(i);
            hm.put(nums[i],ls);
        }
        return false;
    }
}