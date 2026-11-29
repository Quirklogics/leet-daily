class Solution {
    int[] parent;
    int[] rank;
    public int find(int x){
        if(parent[x] == x) return x;

        return parent[x] = find(parent[x]);
    }
    public void union(int x, int y){
        int parentX = x;
        int parentY = y;
        if(parentX == parentY) return ;

    if(rank[parentX] > rank[parentY]){
       parent[parentY] = parentX;
    } else if( rank[parentY] > rank[parentX]){
       parent[parentX] = parentY;
    } else{
       parent[parentX] = parentY;
       rank[parentY]++;
    }

    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for(int i = 0; i < n; i++){
            parent[i] = i;
        }
        boolean[] result = new boolean[requests.length];
        for(int i = 0; i < requests.length; i++){
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);
             boolean friend = true;
            if(rootU != rootV){
              for(int[] res : restrictions){
                int x = res[0];
                int y = res[1];

                int rootX = find(x);
                int rootY = find(y);
                if(rootU == rootX && rootV == rootY || rootU == rootY && rootV == rootX){
                    friend = false;
                    break;}}}
            if(friend){
                union(rootU,rootV);
                result[i]= friend;
            }
        }
        return result;
    }
}