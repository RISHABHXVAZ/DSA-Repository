class Solution {
    public int minSwaps(String s) {
        int n = s.length();
        int open = 0;
        for(int i = 0; i < n; i++){
            if(s.charAt(i) == '[') open++;
            if(s.charAt(i) == ']' && open > 0) open--;
        }
        return (open+1)/2;
    }
}