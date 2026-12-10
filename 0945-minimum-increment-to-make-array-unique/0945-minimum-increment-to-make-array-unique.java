class Solution {
    public int minIncrementForUnique(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        Set<Integer> st = new HashSet<>();
        int op = 0;
        for(int i = 0; i < n; i++){
            if(!st.contains(nums[i])){
                st.add(nums[i]);
            }else{
                int k = nums[i-1]+1;
                op += k - nums[i];
                nums[i] = k;
                st.add(nums[i]);
            }
        }
        return op;
    }
}