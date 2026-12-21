class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1, high = 0;
        for(int pile : piles){
            high = Math.max(pile,high);
        }

        int ans = -1;
        while(low <= high){
            int mid = (low+high)/2;

            if(isPossible(mid,piles,h)){
                ans = mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return ans;
    }

    public boolean isPossible(int num, int[] piles, int h){
        int cnt = 0;
        for(int i=0; i<piles.length; i++){
                cnt+= Math.ceil((double)piles[i]/(double)num);
            
            if(cnt > h)
                return false;
        }
        return true;
    }
}
