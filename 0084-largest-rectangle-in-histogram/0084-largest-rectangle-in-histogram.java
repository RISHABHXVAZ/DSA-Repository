class Solution {
    public int largestRectangleArea(int[] nums) {
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int[] pse = new int[n];
        int max = 0;
        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && nums[st.peek()] > nums[i]){
                int idx = st.pop();
                max = Math.max(max, (i-pse[idx]-1)*nums[idx]);
            }
            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        while(!st.isEmpty()){
            int idx = st.pop();
            max = Math.max(max, (n-pse[idx]-1)*nums[idx]);
        }
        return max;
    }
}