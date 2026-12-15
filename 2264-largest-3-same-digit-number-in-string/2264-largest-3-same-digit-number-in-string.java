class Solution {
    public String largestGoodInteger(String num) {
       char ch = ' ';
       for(int i = 2; i < num.length(); i++){
        if(num.charAt(i)==num.charAt(i-1) && num.charAt(i)==num.charAt(i-2)){
            ch = (char) Math.max(ch,num.charAt(i));
        }
       } 
       return ch == ' ' ? "" : new String(new char[] {ch,ch,ch});
    }
}