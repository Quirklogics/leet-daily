class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] arr = new int[26];
        Arrays.fill(arr,-1);
        long result = 0;
        for(int i = 0; i < n; i++){
            int ch = s.charAt(i) - 'a';
            long left = i - arr[ch];
            long right = n - i;
            result += left * right;
            arr[ch] = i;
        }
        return result;
    }
}