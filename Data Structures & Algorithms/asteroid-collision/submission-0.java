class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int num : asteroids){
            while(!st.isEmpty() && num < 0 && st.peek() > 0){
                int diff = num + st.peek();

                if(diff < 0){
                    st.pop();
                }
                else if(diff > 0)
                    num = 0;
                else {
                    num = 0;
                    st.pop();
                }
            }

            if(num != 0)
                st.push(num);
        }
        int[] ans = new int[st.size()];
        int i = 0;
        for(int s : st){
            ans[i++] = s;
        }

        return ans;
    }
}