class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;

        long min1 = 100001, min2 = 100001;
        long max1 = -100001, max2 = -100001;

        for(int x: nums){
            if(x > max2){
                if(x >= max1){
                    max2 = max1;
                    max1 = x;
                }
                else{
                    max2 = x;
                }
            }
        
            if(x < min2){
                if(x <= min1){
                    min2 = min1;
                    min1 = x;
                }
                else{
                    min2 = x;
                }
            }
        }
        long ans1 = Math.max(max1 * max2 * 100000, min1 * min2 * 100000);
        return Math.max(ans1, min1 * max1 * -100000);
    }
}