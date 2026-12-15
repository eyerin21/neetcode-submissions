class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<n; i++){
            char c = s.charAt(i);
            if((c >= 'a' && c <= 'z') 
            || (c >= 'A' && c <= 'Z') 
            || (c >= '0' && c <= '9')){
                sb.append(Character.toLowerCase(c));
            }
        }

        int left = 0, right = sb.length()-1;

        while(left <= right){
            if(sb.charAt(left) != sb.charAt(right))
                return false;
            left++;
            right--;
        }
        return true;
    }
}
