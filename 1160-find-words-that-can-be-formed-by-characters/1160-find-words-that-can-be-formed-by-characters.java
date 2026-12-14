class Solution {
    public int countCharacters(String[] words, String chars) {
    int[] ch = new int [26];
    for(char c : chars.toCharArray()){
          ch[c - 'a']++;
    }
    int res = 0;
    for(String wrd : words){
        int[] cnt = new int[26];
          for(char c : wrd.toCharArray()){
          cnt[c - 'a']++;
    }
    boolean ans = true;
    for(int i = 0; i < 26; i++){
        if(cnt[i] > ch[i]){
            ans = false; break;
        }}
        if(ans){
            res += wrd.length();
        }
    }
    return res;
    }
}