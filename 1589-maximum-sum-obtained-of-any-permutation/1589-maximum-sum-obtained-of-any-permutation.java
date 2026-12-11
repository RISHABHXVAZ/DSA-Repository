class Solution {
    public int maxSumRangeQuery(int[] nums, int[][] requests) {
        int n = nums.length;
        int mod = 1000000007;
        int[] diff = new int[n];
        PriorityQueue<Long> pq1 = new PriorityQueue<>();
       
        for(int i = 0; i < requests.length; i++){
            int u = requests[i][0];
            int v = requests[i][1];
            diff[u] += 1;
            if(v+1 < n) diff[v+1] -= 1;
        }
        pq1.add((long)diff[0]);
        for(int i = 1; i < n; i++){
            diff[i] += diff[i-1];
            pq1.add((long)diff[i]);
        }

        Arrays.sort(nums);
        long ans = 0;
        for(int i = 0; i < n; i++){
            ans = (ans + pq1.poll() * nums[i]);
        }

        return (int)(ans % mod);
    }
}