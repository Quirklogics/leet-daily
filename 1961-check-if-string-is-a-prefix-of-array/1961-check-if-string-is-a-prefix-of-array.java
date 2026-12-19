class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuffer st = new StringBuffer();
        for(String wrd : words){
            st.append(wrd);
            if(st.toString().equals(s))
                return true;
        }
        return false;
    }
}