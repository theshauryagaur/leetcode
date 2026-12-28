class Solution {
    // public void helper(int[] lights, int i, int v){
    //     if(i == n) return;

    //     int currV = lights[i];
    //     if(currV != 0){
    //         if(currV >= v){
    //             lights[i] = -currV;
    //             helper(lights, i+1, currV - 1);
    //         }
    //         return;
    //         // else helper(lights, i+1, v - 1);
    //     }
    //     lights[i] = 1;

    //     helper(lights, i+1, v - 1);
    //     return;
    // }
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] sweep = new int[n+1];

        for(int i=0; i<n; i++){
            int v = lights[i];

            if(lights[i] != 0){
                int l = Math.max(0, i - v);
                int r = Math.min(n, i+v+1);

                sweep[l] += 1;
                sweep[r] -= 1;

            }
        }

        int ans = 0, curr = 0;
        int len = 0;
        for(int i=0; i<n; i++){
            curr += sweep[i];
            if(sweep[i] > 0){
                ans += (len + 2)/3;
                len = 0;
            }
            if(curr == 0) len++;

        }
        ans += (len + 2)/3;
        

        return ans;
    }
}