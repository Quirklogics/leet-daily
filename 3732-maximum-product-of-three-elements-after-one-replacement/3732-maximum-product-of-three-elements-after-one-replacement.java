class Solution {
    public long maxProduct(int[] nums) {
        long max = Integer.MIN_VALUE;
        long smax = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            if(Math.abs(nums[i]) > max){
                smax = max;
                max = Math.abs(nums[i]);
            } else if(Math.abs(nums[i]) > smax){
                smax = Math.abs(nums[i]);
            }
        }
        return (long)(max * smax * 1e5);
    }
}