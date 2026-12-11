class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        int n = arr.length;
        Arrays.sort(arr);
        int diff = Integer.MAX_VALUE;
        for(int i = 0; i < n-1; i++){
            diff = Math.min(diff, Math.abs(arr[i] - arr[i+1]));
        }

        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0; i < n-1; i++){
            if(Math.abs(arr[i] - arr[i+1]) == diff){
                ans.add(new ArrayList<>(Arrays.asList(arr[i], arr[i+1])));
            }
        }

        return ans;
    }
}