class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefix = new long[n+1];
        long[] preCost = new long[n+1];
        for(int i=0; i<n; i++){
            prefix[i+1] = prefix[i] + nums[i];
        }
        for(int i=0; i<n; i++){
            preCost[i+1] = preCost[i] + cost[i];
        }
        
        long[] dp = new long[n+1];
        dp[n-1] = (prefix[n] + k) * (cost[n-1]);

        for(int i=n-2; i>=0; i--){
            long costI = Long.MAX_VALUE;
            for(int j = i; j < n; j++){
                long costJ = (prefix[j+1] + k) * (preCost[j+1] - preCost[i]) + dp[j+1] + k * (preCost[n] - preCost[j+1]);
                costI = Math.min(costI, costJ);
            }
            dp[i] = costI;
        }

        return dp[0];
    }
}
