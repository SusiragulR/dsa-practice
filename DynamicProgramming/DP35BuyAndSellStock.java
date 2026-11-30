package DynamicProgramming;

public class DP35BuyAndSellStock {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int minPriceSoFar = prices[0];

        for(int i=1; i<prices.length; i++) {
            profit = Math.max( prices[i]-minPriceSoFar, profit );
            minPriceSoFar = Math.min( minPriceSoFar, prices[i] );
        }

        return profit;
    }

    //This comes under DP as we remember the minPriceSoFar and remembering something all along and reusing it is DP
}
