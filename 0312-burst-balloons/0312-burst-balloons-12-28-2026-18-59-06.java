class Solution {
    int n;
    int[][] dp;
    public int help(int[] nums, int l, int r) {
        if(l > r) return 0;
        if(l == r){
            int temp = nums[l];

            if(l - 1 >= 0) temp *= nums[l-1];
            if(r + 1 < n) temp *= nums[r+1];
            return temp;
        }

        if(dp[l][r] != -1) return dp[l][r];

        int max = Integer.MIN_VALUE;

        for(int i=l; i<=r; i++){
            int left = nums[l-1];
            int right = nums[r+1];
            // int left = (i == l) ? 1 : nums[l-1];
            // int right = (i == r) ? 1 : nums[r+1];


            max = Math.max(max, help(nums, l, i-1) + left*nums[i]*right + help(nums, i+1, r));
        }

        return dp[l][r] = max;
         
    }
    public int maxCoins(int[] nums) {
        int m = nums.length;

        int[] arr = new int[m+2];
        for(int i=0; i<m; i++) arr[i+1] = nums[i];
        arr[0] = 1; arr[m+1] = 1;

        n = arr.length;
        dp = new int[n][n];
        for(int i=0; i<n; i++){
            Arrays.fill(dp[i], -1);
        }

        return help(arr, 1, n-2);
    }
}