class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for(int[] rows : dp)
            Arrays.fill(rows,-1);
        return fn(prices,0,n,1,dp);
    }

    public int fn(int[] prices, int idx, int n, int buy, int[][] dp){
        if(idx == n)
            return 0;

        if(dp[idx][buy] != -1)
            return dp[idx][buy];

        int maxi = Integer.MIN_VALUE;
        if(buy == 1){
          maxi = Math.max(-prices[idx] + fn(prices,idx+1,n,0,dp),fn(prices,idx+1,n,1,dp));
        }
        else{
            maxi = Math.max(prices[idx] + fn(prices,idx+1,n,1,dp),fn(prices,idx+1,n,0,dp));
        }
        return dp[idx][buy] = maxi;
    }
}