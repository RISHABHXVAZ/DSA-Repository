class Solution {
    public long dividePlayers(int[] skill) {
        int n = skill.length;
        Arrays.sort(skill);
        long val = skill[0] + skill[n-1];
        long ans = 0;
        int i = 0, j = n-1;
        while(i < j){
            if(skill[i] + skill[j] != val) return -1;
            ans += (long)(skill[i] * skill[j]);
            i++;
            j--;
        }
        return ans;
    }
}