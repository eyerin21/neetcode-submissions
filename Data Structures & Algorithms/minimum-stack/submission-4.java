class MinStack {
    Stack<Long> st;
    long mini;

    public MinStack() {
        st = new Stack<>();
    }
    
    public void push(int val) {
        if(st.isEmpty()){
            st.push(0L);
            mini = val;
        }
        else{
            st.push(val - mini);
            mini = Math.min(val,mini);
        }
    }
    
    public void pop() {
        if(st.isEmpty())
            return;

        long pop = st.pop();

        if(pop < 0)
            mini = mini - pop;
    }
    
    public int top() {
        long top = st.peek();

        if(top > 0)
            return (int)(top + mini);
        else    
            return (int)mini;
    }
    
    public int getMin() {
        return (int)mini;
    }
}
