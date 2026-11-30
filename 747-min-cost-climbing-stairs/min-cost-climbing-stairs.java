class Solution {
    public int minCostClimbingStairs(int[] cost) {
        Stack<Integer> st = new Stack<>();
        st.push(cost[0]);
        st.push(cost[1]);
       for(int i =2; i<cost.length; i++){
        int prev1 = st.pop();
        int prev2 = st.peek();
        st.push(prev1);
        int curr = cost[i] + Math.min(prev1 , prev2);
        st.push(curr);
       } 
       return Math.min(st.pop(),st.pop());
    }
}