class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int n = nums.length;
        int[] prefix = new int[n];
        prefix[0] = nums[0];
        for(int i = 1; i < n; i++){
            prefix[i] = prefix[i-1] + nums[i];
        }

        Map<Integer, Integer> mpp = new HashMap<>();
        mpp.put(0, -1);
        for(int r = -1; r < n-1; r++){
            int x = prefix[r+1] % k;
            if(mpp.containsKey(x) && r+1-mpp.get(x) > 1){
                return true;
            }
            if(!mpp.containsKey(x)) mpp.put(x, r+1);
        }

        return false;
    }
}