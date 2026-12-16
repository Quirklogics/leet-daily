class Solution {
    public int longestSubarray(int[] nums) {
       int n = nums.length;
       int prev = 0;
       int res = 1;
       int i = 0;
       while(i < n){
        int j = i;
        while(j+1 < n && nums[j] <= nums[j+1])
        j++;

        int len = j - i + 1;

        res = Math.max(res, Math.min(n,len+1));

        if(i >= 2){
            boolean left = (nums[i-2] <= nums[i]);
            boolean curr = (i +1 < n) && (nums[i - 1] <= nums[i+1]);
            if(curr || left){
              res = Math.max(prev + len, res);
            }
        }
        prev = len;
        i = j+1;
       } 
       return res;
    }
}