class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n+1][2];
        for(int[] rows : dp)
            Arrays.fill(rows,0);

        for(int buy=0; buy<2; buy++)
            dp[n][buy] = 0;

        for(int idx=n-1; idx>=0; idx--){
            for(int buy=0; buy<2; buy++){
                int maxi = Integer.MIN_VALUE;
                if(buy == 1){
                    maxi = Math.max(-prices[idx] + dp[idx+1][0],dp[idx+1][1]);
                }
                else{
                    maxi = Math.max(prices[idx] + dp[idx+1][1],dp[idx+1][0]);
                }
                dp[idx][buy] = maxi;
            }
        }
        return dp[0][1];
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