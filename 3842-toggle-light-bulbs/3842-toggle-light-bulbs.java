class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> mp = new HashMap<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int n : bulbs){
            mp.put(n,mp.getOrDefault(n, 0) +1);
        } for(Integer key : mp.keySet()){
            if(mp.get(key) % 2 != 0){
                ans.add(key);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}