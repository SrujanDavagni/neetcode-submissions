class Solution {
    int timeTaken(int[] piles, int k){
        int n = piles.length;
        int time = 0;
        for(int i = 0; i < n; i++){
            time += Math.ceil((double)piles[i] / (double)k);
        }
        return time;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        Arrays.sort(piles);
        int low = 1;
        int high = piles[n - 1];
        int ans = -1;
        while(low <= high){
            int mid = low + (high - low) / 2;
            int time = timeTaken(piles, mid);
            if(time <= h){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }
}
