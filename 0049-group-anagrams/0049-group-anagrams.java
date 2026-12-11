class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n = strs.length;
        Map<String, List<Integer>> mpp = new HashMap<>();
        for(int i = 0; i < n; i++){
            char[] ch = strs[i].toCharArray();
            Arrays.sort(ch);
            String str = new String(ch);
            mpp.computeIfAbsent(str, k -> new ArrayList<>()).add(i);
        }

        List<List<String>> ans = new ArrayList<>();
        int k = 0;
        for(List<Integer> it : mpp.values()){
            ans.add(new ArrayList<>());
            for(int i : it){
                ans.get(k).add(strs[i]);
            }
            k++;
        }
        return ans;
    }
}