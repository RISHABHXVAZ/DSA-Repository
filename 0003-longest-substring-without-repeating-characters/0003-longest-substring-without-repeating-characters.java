class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        Map<Character, Integer> mpp = new HashMap<>();
        int len = 0;
        int i = 0;
        for(int j = 0; j < n; j++){
            char ch = s.charAt(j);
            while(mpp.containsKey(ch)){
                mpp.put(s.charAt(i), mpp.get(s.charAt(i))-1);
                if(mpp.get(s.charAt(i)) == 0) mpp.remove(s.charAt(i));
                i++;
            }
            mpp.put(ch, 1);
            len = Math.max(len, j-i+1);
        }
        return len;
    }
}