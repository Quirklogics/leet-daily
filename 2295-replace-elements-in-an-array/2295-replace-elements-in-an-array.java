class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i],i);
        }
        for(int [] opr : operations){
            int to = opr[0];
            int from = opr[1];

            int idx = map.get(to);
            
            nums[idx] = from;

            map.remove(to);
            map.put(from, idx);
        }
        return nums;
    }
}