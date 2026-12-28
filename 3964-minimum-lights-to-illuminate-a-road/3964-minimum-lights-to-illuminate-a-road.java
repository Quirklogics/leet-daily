class Solution {
    public int minLights(int[] l) {
        int n = l.length;
        int[] diff = new int [n+1];
        for(int i = 0; i < n; i++){
            if(l[i] > 0){
            int strt = Math.max(0, i - l[i]);
            int end = Math.min(n - 1, i + l[i]);
            diff[strt]++;
            diff[end+1]--;
            }
        }
        int sum = 0;
        int ans =0;
        int count =0;
        for(int i = 0; i < n; i++){
            sum += diff[i];
            if(sum == 0){
             count++;
            } else{
                ans+= (count+2)/3;
                count = 0;
            }
        }
        ans += (count +2)/3;
        return ans;
    }
}