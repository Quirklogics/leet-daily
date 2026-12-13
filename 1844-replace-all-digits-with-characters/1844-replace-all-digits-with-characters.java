class Solution {
    public String replaceDigits(String s) {
       StringBuilder st = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
              if(i == 0 || !Character.isDigit(s.charAt(i))){
                st.append(s.charAt(i));
              } else{
                st.append((char)(s.charAt(i - 1) + (s.charAt(i) - '0')));
              }
        }
        return st.toString();
    }
}