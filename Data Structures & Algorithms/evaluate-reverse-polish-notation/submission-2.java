class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for(String str : tokens){
            if(str.equals("+")){
                int newTop = st.pop() + st.pop();
                st.push(newTop);
            }
            else if(str.equals("-")){
                int a = st.pop();
                int b = st.pop();
                int newTop = b - a;
                st.push(newTop);
            }
            else if(str.equals("*")){
                int newTop = st.pop() * st.pop();
                st.push(newTop);
            }
            else if(str.equals("/")){
                int a = st.pop();
                int b = st.pop();
                int newTop = b / a;
                st.push(newTop);
            }
            else{
                st.push(Integer.parseInt(str));
            }
        }

        return st.peek();
    }
}
