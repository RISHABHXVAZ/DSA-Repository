class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> mpp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            mpp.put(nums[i], mpp.getOrDefault(nums[i], 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> mpp.get(a) - mpp.get(b));
        for (int key : mpp.keySet()) {
            if (pq.size() < k) {
                pq.add(key);
                continue;
            }
            if (mpp.get(pq.peek()) < mpp.get(key)) {
                pq.poll();
                pq.add(key);
            }
        }

        int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
            ans[i] = pq.poll();
        }
        return ans;
    }
}