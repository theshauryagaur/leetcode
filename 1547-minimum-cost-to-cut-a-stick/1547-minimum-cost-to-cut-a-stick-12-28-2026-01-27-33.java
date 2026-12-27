class Solution {
    public int help(int l, int r, int[] cut, int[][] dp){
        if(r - l <= 1) return 0;

        if(dp[l][r] != -1)  return dp[l][r];

        int min = Integer.MAX_VALUE;

        for(int i=l+1; i<r; i++){
            min = Math.min(min, help(l, i, cut, dp) + help(i, r, cut, dp));
        }
        min += cut[r] - cut[l];
        return dp[l][r] = min;
    }
    public int minCost(int n, int[] cuts) {
        int[] cut = new int[cuts.length+2];
        Arrays.sort(cuts);

        int m = cut.length;
        int[][] dp = new int[m][m];

        for(int i=0; i<m; i++) Arrays.fill(dp[i], -1);

        for(int i=0; i<cuts.length; i++) cut[i+1] = cuts[i];
        cut[cut.length-1] = n;

        return help(0, m-1, cut, dp);
    }
}