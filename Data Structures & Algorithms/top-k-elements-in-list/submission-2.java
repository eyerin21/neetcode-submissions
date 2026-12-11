class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n =  nums.length;
        HashMap<Integer,Integer> hm = new HashMap<>();
        List<Integer>[] freq = new ArrayList[n+1];

        for(int i=0; i<=n; i++){
            freq[i] = new ArrayList<>();
        }

        for(int num : nums){
            hm.put(num,hm.getOrDefault(num,0)+1);
        }

        for(int key : hm.keySet()){
            freq[hm.get(key)].add(key);
        }

        int[] ans = new int[k];
        int idx = 0;
        for(int i=n; i>=0; i--){
            for(int it : freq[i]){
                ans[idx++] = it;
                if(idx == k)
                    return ans;
            }
        }
        return ans;
    }
}
