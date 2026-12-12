class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int maxf = 0;
        Map<Character, Integer> mpp = new HashMap<>();
        int i = 0;
        int ans = 0;
        for(int j = 0; j < n; j++){
            mpp.put(s.charAt(j), mpp.getOrDefault(s.charAt(j), 0) + 1);
            maxf = Math.max(maxf, mpp.get(s.charAt(j)));
            while(j-i+1-maxf > k){
                mpp.put(s.charAt(i), mpp.get(s.charAt(i))-1);
                i++;
            }
            ans = Math.max(ans, j-i+1);
        }
        return ans;
    }
}