class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long first = 0, last = 0;
        long min = Long.MAX_VALUE;
        int ans = -1;

        for(int i=0; i<n; i++){
            last += nums[i];
        }

        for(int i=0; i<n; i++){
            last -= nums[i];
            first += nums[i];

            long diff = i == n-1 ? Math.abs(first/n) : Math.abs(first/(i+1) - last/(n-i-1));
            if(min > diff){
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}