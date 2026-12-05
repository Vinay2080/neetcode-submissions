class Solution {
    public int maxProfit(int[] prices) {
        int sell = 0;
        int left, right, profit;
        int maxProfit = 0;
        for(int i = 0; i < prices.length; i++){
            int buy = i;
            profit = prices[buy] - prices[sell];
            if(maxProfit < profit){
                maxProfit = profit;
            }
            if(prices[buy] < prices[sell]){
                sell = buy;
            }
        }
        return maxProfit;
    }
}
