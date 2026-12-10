class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hm = new HashMap<>();

        for(String s : strs){
            int[] freq = new int[26];
            for(char c : s.toCharArray()){
                freq[c - 'a']++;
            }
            String s1 = Arrays.toString(freq);
            List<String> tmp = hm.getOrDefault(s1,new ArrayList<>());
            tmp.add(s);
            hm.put(s1,tmp);
        }

        List<List<String>> ans = new ArrayList<>();
        for(String s : hm.keySet()){
            ans.add(hm.get(s));
        }
        return ans;
    }
}
