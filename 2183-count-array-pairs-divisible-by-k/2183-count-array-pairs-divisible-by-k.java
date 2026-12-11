class Solution {
    long gcd(long a, long b){
        if(b == 0) return a;
        return gcd(b, a%b); 
    }
    public long countPairs(int[] nums, int k) {
        int n = nums.length;
        Map<Long, Long> mpp = new HashMap<>();
        long count = 0;
        for(int i = 0; i < n; i++){
            long d = gcd(nums[i], k);
            long needed = k/d;
            for(long key : mpp.keySet()){
                if(key % needed == 0){
                    count += mpp.get(key);
                }
            }
            mpp.put(d, mpp.getOrDefault(d,0L)+1);
        }
        return count;
    }
}