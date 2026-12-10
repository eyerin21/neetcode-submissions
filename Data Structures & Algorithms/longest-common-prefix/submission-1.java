class Solution {
    public String longestCommonPrefix(String[] strs) {
        int minLen = Integer.MAX_VALUE;
        String rev = "";

        for(String s : strs){
            minLen = Math.min(minLen,s.length());
        }

        for(int i=0; i<minLen; i++){
            for(int j=1; j<strs.length; j++){
                if(strs[j].charAt(i) != strs[0].charAt(i)){
                    return rev;
                }
            }
            rev = rev + strs[0].charAt(i);
        }
        return rev;
    }
}