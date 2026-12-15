class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        if(m > n) return findMedianSortedArrays(nums2, nums1);
        int half = (m + n)/2;
        int low = -1, high = m-1;
        while(low <= high){
            int i = low + (high-low)/2;
            int j = half-i-2;
            int aLeft  = (i >= 0) ? nums1[i] : Integer.MIN_VALUE;
            int aRight = (i + 1 < m) ? nums1[i + 1] : Integer.MAX_VALUE;
            int bLeft  = (j >= 0) ? nums2[j] : Integer.MIN_VALUE;
            int bRight = (j + 1 < n) ? nums2[j + 1] : Integer.MAX_VALUE;

            if (aLeft > bRight) {
                high = i - 1;
            } else if (bLeft > aRight) {
                low = i + 1;
            } else {
                if ((m + n) % 2 == 0) {
                    return (Math.max(aLeft, bLeft) + Math.min(aRight, bRight)) / 2.0;
                } else {
                    return Math.min(aRight, bRight);
                }
        }
        }

        return -1;
    }
}