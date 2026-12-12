class Solution {
    public String minWindow(String s, String t) {
        int m = s.length();
        int n = t.length();
        Map<Character, Long> mppT = new HashMap<>();
        for(char ch : t.toCharArray()){
            mppT.put(ch, mppT.getOrDefault(ch, 0L) + 1L);
        }

        Map<Character, Long> mppS = new HashMap<>();
        long got = 0;
        long len = Long.MAX_VALUE;
        String ans = "";
        int i = 0;
        for(int j = 0; j < m; j++){
            char ch = s.charAt(j);
            mppS.put(ch, mppS.getOrDefault(ch, 0L) + 1L);
            if(mppT.containsKey(ch) && mppS.get(ch).equals(mppT.get(ch))) got++;
            while(i <= j && got == mppT.size()){
                if(j-i+1 < len){
                    len = j-i+1;
                    ans = s.substring(i, j+1);
                }
                char ch2 = s.charAt(i);
                if(mppT.containsKey(ch2) && mppT.get(ch2).equals(mppS.get(ch2))) got--;
                mppS.put(ch2, mppS.get(ch2)-1L);
                i++;
            }
        }
            
        return ans;
    }
}