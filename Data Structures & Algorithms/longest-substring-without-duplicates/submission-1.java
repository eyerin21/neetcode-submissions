class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hs = new HashSet<>();
        int n = s.length();
        int left = 0, right = 0;
        int len = 0;

        while(right < n){
            char c = s.charAt(right);
            while(hs.contains(c)){
                hs.remove(s.charAt(left));
                left++;
            }

            len = Math.max(len,right-left+1);
            hs.add(c);
            right++;
        }
        return len;
    }
}
