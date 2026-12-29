class Solution {
    public int countSquares(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int[][] dp = new int[m+1][n+1];
        int ans = 0;
        for(int i=m-1; i>=0; i--){
            for(int j=n-1; j>=0; j--){
                if(mat[i][j] == 1){
                    if(i == m-1 || j == n-1) {
                        dp[i][j] = 1;
                    }
                    else dp[i][j] = Math.min(dp[i+1][j], Math.min(dp[i][j+1], dp[i+1][j+1])) + 1;

                    int x = dp[i][j];
                    ans += x;
                }
            }
        }

        return ans;
    }
} 