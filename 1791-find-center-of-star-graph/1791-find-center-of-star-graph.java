class Solution {
    public int findCenter(int[][] edges) {
     int d1 = edges[0][0];
     int d2 = edges[0][1];
     if(d1 == edges[1][0] || d1 == edges[1][1]) return d1;
     return d2;
    }
}