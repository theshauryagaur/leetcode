class Solution {
    int m, n;
    public boolean isValid(int i, int j){
        if(i>=0 && i<m && j>=0 && j<n) return true;
        return false;
    }
    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;

        List<int[]> list = new ArrayList<>();
        boolean[][] visi = new boolean[m][n];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(!visi[i][j] && land[i][j] == 1){
                    Queue<int[]> q = new ArrayDeque<>();
                    q.offer(new int[]{i, j});
                    visi[i][j] = true;

                    int lands = 0;
                    int xMin = 400, yMin = 400;
                    int xMax = -400, yMax = -400;

                    while(!q.isEmpty()){
                        int[] curr = q.poll();
                        int x = curr[0], y = curr[1];
                        lands++;

                        xMin = Math.min(xMin, x);
                        yMin = Math.min(yMin, y);

                        xMax = Math.max(xMax, x);
                        yMax = Math.max(yMax, y);

                        if(isValid(x+1,y) && !visi[x+1][y] && land[x+1][y] == 1) {
                            q.offer(new int[]{x+1, y});
                            visi[x+1][y] = true;
                        }
                        if(isValid(x,y+1) && !visi[x][y+1] && land[x][y+1] == 1) {
                            q.offer(new int[]{x, y+1});
                            visi[x][y+1] = true;
                        }
                        if(isValid(x,y-1) && !visi[x][y-1] && land[x][y-1] == 1) {
                            q.offer(new int[]{x, y-1});
                            visi[x][y-1] = true;
                        }
                    }
                    
                    if(lands == (xMax - xMin + 1) * (yMax - yMin + 1)){
                        list.add(new int[]{xMin, yMin, xMax, yMax});
                    }
                }
            }
        }

        int[][] ans = new int[list.size()][4];
        for(int i=0; i<list.size(); i++){
            ans[i] = list.get(i);
        }

        return ans;

        // int[][] dp = new int[m+1][n+1];

        // int[][][] lr = new int[m][n][2];

        // int[][][] ud = new int[m][n][2];

        // for(int i=0; i<m; i++){
        //     for(int j=0; j<n; j++){
        //         if(j == 0) {
        //             lr[i][j][0] = land[i][j];
        //             lr[i][n-1][1] = land[i][n-1];

        //         }

        //         else {
        //             lr[i][j][0] = (land[i][j] == 0) ? 0 : lr[i][j-1][0] + 1;
        //             lr[i][n-1-j][1] = (land[i][j] == 0) ? 0 : lr[i][n-j][0] + 1;
        //         }
        //     }
        // }

        // for(int j=0; j<n; j++){
        //     for(int i=0; i<m; i++){
        //         if(i == 0) {
        //             ud[i][j][0] = land[i][j];
        //             ud[i][n-1][1] = land[i][n-1];

        //         }

        //         else {
        //             ud[i][j][0] = (land[i][j] == 0) ? 0 : lr[i][j-1][0] + 1;
        //             ud[i][n-1-j][1] = (land[i][j] == 0) ? 0 : lr[i][n-j][0] + 1;
        //         }
        //     }
        // }

        // for(int i=m-1; i>=0; i--){
        //     for(int j=n-1; j>=0; j--){
                
        //     }
        // }
    }
}