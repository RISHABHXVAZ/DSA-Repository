class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        int i = 0;
        while(i < n){
            int req = - nums[i];
            int j = i+1;
            int k = n-1;
            while(j < k){
                int sum = nums[j] + nums[k];
                if(sum == req){
                    ans.add(new ArrayList<>(Arrays.asList(nums[i], nums[j], nums[k])));
                    j++;
                    k--;
                    while(j < n && nums[j] == nums[j-1]) j++;
                    while(k >= 0 && nums[k] == nums[k+1]) k--;
                }else if(sum < req){
                    j++;
                }else {
                    k--;
                }
            }
            i++;
            while(i < n && nums[i] == nums[i-1]) i++;
        }
        return ans;
    }
}