package DynamicProgramming;

public class DP38BuyAndSellStockIV {
    // obtained from previous solution
    public int maxProfit(int k, int[] prices) {
        int[][] next = new int[2][k+1];
        int[][] curr = new int[2][k+1];

        for(int i=prices.length-1; i>=0; i--) {
            for(int canBuy=0; canBuy<=1; canBuy++) {
                for(int capacity=1; capacity<=k; capacity++) {
                    if( canBuy == 1 ) {
                        int buy =  next[0][capacity] - prices[i];
                        int dontBuy = next[1][capacity];

                        curr[canBuy][capacity] = Math.max( buy, dontBuy );
                    } else {
                        int sell =  next[1][capacity-1] + prices[i];
                        int dontSell = next[0][capacity];

                        curr[canBuy][capacity] = Math.max( sell, dontSell );
                    }
                }
            }

            int[][] temp = next;
            next = curr;
            curr = temp;
        }

        return next[1][k];
    }
}
