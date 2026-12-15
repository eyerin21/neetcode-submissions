class Solution {
    public String mergeAlternately(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int l1 = 0, l2 = 0;

        StringBuilder sb = new StringBuilder();
        while(l1 < m && l2 < n){
            sb.append(word1.charAt(l1));
            sb.append(word2.charAt(l2));
            l1++;
            l2++;
        }

        if(l1 < m){
            sb.append(word1.substring(l1));
        }

        if(l2 < n){
            sb.append(word2.substring(l2));
        }


        return sb.toString();
    }
}