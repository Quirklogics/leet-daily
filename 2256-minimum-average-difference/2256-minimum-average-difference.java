class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for(int i = 0; i < n; i++){
           sum += nums[i];
        }
        int res = Integer.MAX_VALUE;
        int index = -1;
        long lSum = 0;
        long rSum = 0;
        for(int i = 0; i < n; i++){
            lSum += nums[i];
            rSum = sum - lSum;

            int lCount = i + 1;
            int rCount = n - lCount;

            long lav = lSum/lCount;
            long rav = (rCount == 0) ? 0 : rSum/rCount;

            int curr = (int) Math.abs(lav - rav);
            if(curr < res){
                res = curr;
                index = i;
            }
        }
        return index;
    }
}