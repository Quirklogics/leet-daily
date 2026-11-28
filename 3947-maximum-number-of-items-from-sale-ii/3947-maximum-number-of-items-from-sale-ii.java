class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int cheap = Integer.MAX_VALUE;
        int[] freq = new int[n+1];
        for(int[] val : items){
        int f = val[0];
        int p = val[1];
        freq[f]++;
        cheap = Math.min(p,cheap);
        }
        int[] facSum = new int[n+1];
        for(int i = 1; i <= n; i++){
            for(int j = i; j <= n; j += i){
                facSum[i] += freq[j]; 
            }
        }
        List<int[]> unit = new ArrayList<>();
        for(int[] val : items){
        int f = val[0];
        int p = val[1];
        int cnt = facSum[f] -1;{
            if(cnt > 0 && p < 2*cheap){
                unit.add(new int[]{p,cnt});
            }}}
        unit.sort((a,b) -> Integer.compare(a[0],b[0]));
        int result = 0;
        for(int[] val : unit){
        int f = val[1];
        int p = val[0];
        int k = Math.min(f,budget/p);
        budget -= k*p;
        result += 2*k;
        }
        result += budget/cheap;
        return result;
    }
}