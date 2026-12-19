class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int i = 0;
       for(String st : words){
        for(char ch : st.toCharArray()){
            if(i < n && ch == s.charAt(i)){
                i++;
            } else{
                return false;
            }
        }
        if(i == n){
            return true;
        }
       } 
       return false;
    }
}