class Solution {
    int[] parent;
    int[] rank;
    public int find(int x){
        if(parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }
    void union(int x, int y){
        int parentX = find(x);
        int parentY = find(y);
        if(parentX == parentY) return;
        if(rank[parentX] > rank[parentY]){
            parent[parentY] = parentX;
        } else if(rank[parentY] > rank[parentX]){
            parent[parentX] = parentY;
        } else{
            parent[parentX] = parentY;
            rank[parentY]++;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];
        for(int i = 0; i < n; i++){
           parent[i] = i;
        }
        for(List<Integer> list : pairs){
            union(list.get(0), list.get(1));
        }
        Map<Integer,List<Integer>> mp = new HashMap<>();
        for (int i = 0; i < n; i++)
            mp.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
            
        char[] res = s.toCharArray();
        for (List<Integer> indices : mp.values()) {
            char[] chars = new char[indices.size()];
            for (int k = 0; k < indices.size(); k++)
                chars[k] = s.charAt(indices.get(k));

            Arrays.sort(chars);

            for (int k = 0; k < indices.size(); k++)
                res[indices.get(k)] = chars[k];
        }

        return new String(res);
    }
}