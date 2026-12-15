class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int left = 0, right = n-1;

        while(left < right){
            while(left < right && !isAlpha(s.charAt(left)))
                left++;
            while(left < right && !isAlpha(s.charAt(right)))
                right--;
                
            if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right)))
                return false;
            left++;
            right--;
        }
        return true;
    }

    public boolean isAlpha(char c){
        if((c >= 'a' && c <= 'z') 
            || (c >= 'A' && c <= 'Z') 
            || (c >= '0' && c <= '9')){
                return true;
            }
            return false;
    }
}
