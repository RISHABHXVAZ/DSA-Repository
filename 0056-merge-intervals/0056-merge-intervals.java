class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        for(int i = 0; i < n; i++){
            int u = intervals[i][0];
            int v = intervals[i][1];
            if(ans.isEmpty() || u > ans.get(ans.size()-1).get(1)){
                ans.add(new ArrayList<>(Arrays.asList(u, v)));
            }else{
                int lastu = ans.get(ans.size()-1).get(0);
                int lastv = ans.get(ans.size()-1).get(1);
                ans.set(ans.size()-1, new ArrayList<>(Arrays.asList(lastu, Math.max(lastv, v))));
            }
        }

        int[][] res = new int[ans.size()][2];
        for(int i = 0; i < res.length; i++){
            res[i][0] = ans.get(i).get(0);
            res[i][1] = ans.get(i).get(1);
        }
        return res;
    }
}