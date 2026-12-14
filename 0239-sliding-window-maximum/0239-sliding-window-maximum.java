class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> nums[b] - nums[a]);
        int[] ans = new int[n-k+1];
        int r = 0;
        int i = 0;
        for(int j = 0; j < n; j++){
            pq.add(j);
            if(j-i+1 < k) continue;

            while(pq.peek() <= j-k) pq.poll();
            ans[r++] = nums[pq.peek()];
            
            i++;
        }

        return ans;
    }
}