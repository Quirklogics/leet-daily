class Solution {
    public int secondHighest(String s) {
         int last = Integer.MIN_VALUE;
            int sl= Integer.MIN_VALUE;
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                int d = c - '0';
                if(d > last){
                    sl = last;
                    last = d;
                } else if(d  < last && d > sl) sl = d;
            }
        }
     return (sl == Integer.MIN_VALUE) ? -1 : sl;
    }
}