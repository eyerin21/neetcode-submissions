class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int max = n/3+1;

        Map<Integer,Integer> hm = new HashMap<>();
        for(int num : nums){
            hm.put(num,hm.getOrDefault(num, 0)+1);
        }

        List<Integer> ls = new ArrayList<>();
        for(int key : hm.keySet()){
            int val = hm.get(key);
            if(val >= max)
                ls.add(key);
        }

        return ls;
    }
}