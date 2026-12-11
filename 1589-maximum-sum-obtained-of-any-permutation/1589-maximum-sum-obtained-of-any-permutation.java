class Solution {
    public int maxSumRangeQuery(int[] nums, int[][] requests) {
        int n = nums.length;
        int mod = 1000000007;
        long[] diff = new long[n];
  
       
        for(int i = 0; i < requests.length; i++){
            int u = requests[i][0];
            int v = requests[i][1];
            diff[u] += 1;
            if(v+1 < n) diff[v+1] -= 1;
        }
      
        for(int i = 1; i < n; i++){
            diff[i] += diff[i-1];
        }

        Arrays.sort(nums);
        Arrays.sort(diff);
        long ans = 0;
        for(int i = 0; i < n; i++){
            ans = (ans + (long)nums[i]*diff[i]);
        }

        return (int)(ans % mod);
    }
}