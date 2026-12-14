class Solution {
    long hours(int[] piles, long k){
        long hr = 0;
        for(int i = 0; i < piles.length; i++){
            if(piles[i] % k == 0) hr += piles[i]/k;
            else hr += piles[i]/k+1;
        }
        return hr;
    }
    public int smallestDivisor(int[] piles, int h) {
             int n = piles.length;
        long max = 0;
        for(int i = 0; i < n; i++){
            max = Math.max(max, piles[i]);
        }

        long low = 1, high = max;
        long ans = 0;
        while(low <= high){
            long mid = low + (high-low)/2;
            if(hours(piles, mid) <= h){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return (int)ans;

    }
}