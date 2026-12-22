class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int [26];
        for(char ch : s.toCharArray())
        freq[ch - 'a']++;
        int cnt = 0;
        Arrays.sort(freq);
        for(int i = 0; i < 26 - k; i++)
        cnt += freq[i];

        return cnt;
    }
}