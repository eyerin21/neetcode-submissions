class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<int[]> st = new Stack<>();
        int n = temperatures.length;
        int[] ans = new int[n];
        Arrays.fill(ans,0);
        
        for(int i=0; i<n; i++){
            int temp = temperatures[i];
            while(!st.isEmpty() && temp > st.peek()[0]){
                int[] pair = st.pop();
                ans[pair[1]] = i - pair[1];
            }
            st.push(new int[]{temp,i});
        }
        return ans;
    }
}
