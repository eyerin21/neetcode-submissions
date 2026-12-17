class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        int totalSum = 0;

        for( String str : operations){
            if(str.equals("+")){
                int sum = st.pop();
                int newSum = sum + st.peek();
                st.push(sum);
                st.push(newSum);
                totalSum += newSum;
            }
            else if(str.equals("C")){
                totalSum -= st.pop();
            }
            else if(str.equals("D")){
                int prod = st.peek() * 2;
                totalSum += prod;
                st.push(prod);
            }
            else{
                st.push(Integer.valueOf(str));
                totalSum += st.peek();
            }
        }
        return totalSum;
    }
}