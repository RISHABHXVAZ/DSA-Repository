class Solution {
    public String lastSubstring(String s) {
        int n = s.length();
        String ans = "";
        int i = 0;
        for(int j = 1; j < n; j++){
           char ch1 = s.charAt(i);
           char ch2 = s.charAt(j);
           if(ch2 > ch1) i = j;
           else if(ch1 == ch2){
            int a = i, b = j;
            while(a < n && b < n && s.charAt(a) == s.charAt(b)){
                a++;
                b++;
            }
            if(b < n && s.charAt(a) < s.charAt(b)){
                i = Math.max(a+1, j);
                j = i;
            }else{
                j = b;
            }
           }
        }
        return s.substring(i);
        
    }
}