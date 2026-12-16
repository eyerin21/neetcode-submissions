class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        int left = 0, right = 0, sIdx = -1, cnt = 0;
        int minLen = Integer.MAX_VALUE;
        int[] hash = new int[256];

        for(char c : t.toCharArray()){
            hash[c]++;
        }

        while(right < n) {
            char c = s.charAt(right);
            if(hash[c] > 0)
                cnt++;

            hash[c]--;

            while(cnt == t.length()){
                
                if(right-left+1 < minLen){
                    minLen = right-left+1;
                    sIdx = left;
                }
                hash[s.charAt(left)]++;
                if(hash[s.charAt(left)] > 0){
                    cnt--;
                }
                left++;
                
            }
            right++;
        }

        return sIdx == -1 ? "" : s.substring(sIdx,sIdx+minLen);
    }
}
