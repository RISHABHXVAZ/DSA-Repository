class Solution {
    public int waysToMakeFair(int[] nums) {
        int n = nums.length;
        int loi = n % 2 == 0 ? n-1: n-2;
        int lei = n % 2 == 0 ? n-2: n-1;
        if(n == 1) return 1;
        int[] prefE = new int[n];
        int[] prefO = new int[n];
        prefE[0] = nums[0];
        prefO[1] = nums[1];
        for(int i = 2; i < n; i+=2){
            prefE[i] = prefE[i-2] + nums[i];
           
        } 
        for(int i = 3; i < n; i += 2){
            prefO[i] = prefO[i-2] + nums[i]; 
        }

        int count = 0;
        //check for i = 0
        if(prefO[loi] == (prefE[lei] - nums[0])) count++;
        for(int i = 1; i < n; i++){
            if(i % 2 == 0){
                int es = prefE[i] - nums[i] + prefO[loi] - prefO[i-1];
                int os = prefO[i-1] + prefE[lei] - prefE[i];
                if(es == os) count++;
            }else{
                int es = prefE[i-1] + prefO[loi] - prefO[i];
                int os = prefO[i] - nums[i] + prefE[lei] - prefE[i-1];
                if(es == os) count++;
            }
        }
        return count;
    }
}