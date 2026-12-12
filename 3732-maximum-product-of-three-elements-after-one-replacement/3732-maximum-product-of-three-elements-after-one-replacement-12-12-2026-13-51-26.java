class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;

        long max1 = -100001, max2 = -100001;

        for(int x: nums){
            x = Math.abs(x);
            if(x > max2){
                if(x >= max1){
                    max2 = max1;
                    max1 = x;
                }
                else{
                    max2 = x;
                }
            }
        }
        return max1 * max2 * 100000;
    }
}