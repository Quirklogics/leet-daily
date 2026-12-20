class Solution {
    public long subArrayRanges(int[] nums) {
        long n = nums.length;
        long ans = 0;
        for(int i = 0; i < n; i++){
             long max = nums[i], min = nums[i];
            for(int j = i; j < n; j++){
            max = Math.max(max,nums[j]);
            min = Math.min(min,nums[j]);
            
            ans = ans + (long)(max - min);
        }}
        return ans;
    }
}