class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for(int i = 0; i < n; i++){
        long min = Integer.MAX_VALUE;
        long max = Integer.MIN_VALUE;
            for(int j = i; j < n; j++){
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                sum += max-min;
            }
        }
        return sum;
    }
}