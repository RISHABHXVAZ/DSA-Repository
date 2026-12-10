class Solution {
    public long minimumReplacement(int[] nums) {
        int n = nums.length;
        int i = n - 2;
        long op = 0;
        long bound = nums[n - 1];
        while (i >= 0) {
            if (nums[i] <= bound) {
                bound = nums[i];
                i--;
                continue;
            }
            int k = (int)Math.ceil(nums[i]/(double)bound);
            nums[i] = nums[i]/k;
            op += k-1;
        }
        return op;
    }
}