class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = 0, high = 0;
        for(int wt : weights){
            low = Math.max(wt,low);
            high += wt;
        }

        int ans = -1;
        while(low <= high){
            int mid = low+(high-low)/2;

            if(isPossible(mid,weights,days)){
                high = mid-1;
                ans = mid;
            }
            else{
                low = mid+1;
            }
        }
        return ans;
    }

    public boolean isPossible(int wt, int[] weights, int days){
        int cnt = 1,sum = 0;
        for(int i=0; i<weights.length; i++){
            if(weights[i]+sum > wt){
                cnt++;
                sum = 0;
            }
            sum += weights[i];
            

            if(cnt > days)
                return false;
        }
        return true;
    }
}