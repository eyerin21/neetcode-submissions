class Solution {
    public String decodeString(String s) {
        Stack<Integer> st1 = new Stack<>();
        Stack<String> st2 = new Stack<>();

        StringBuilder curr = new StringBuilder();
        int k = 0;

        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                k = k*10 + (c - '0');
            }
            else if(c == '['){
                st2.push(curr.toString());
                st1.push(k);
                curr = new StringBuilder();
                k=0;
            }
            else if(c == ']'){
                String tmp = curr.toString();
                curr = new StringBuilder(st2.pop());
                int cnt = st1.pop();
                for(int i=0; i<cnt; i++){
                    curr.append(tmp);
                }
            }
            else{
                curr.append(c);
            }
        }

        return curr.toString();
    }
}