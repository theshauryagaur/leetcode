class Solution {
    
    public int maxSumAfterPartitioning(int[] nums, int k) {
        int n = nums.length;

        int[] dp = new int[n+1];

        
        for(int i=0; i<n; i++){
            // max[i+1] = Math.max()
            int l = Math.max(0, i-k+1);
            int max = nums[i];
            for(int j=i; j>=l; j--){
                max = Math.max(max, nums[j]);
                dp[i+1] = Math.max(dp[j] + (i-j+1)*max, dp[i+1]);
            }
                System.out.println(dp[i+1]);
        }
        return dp[n];
    }
}