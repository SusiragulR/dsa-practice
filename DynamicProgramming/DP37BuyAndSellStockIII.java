package DynamicProgramming;

public class DP37BuyAndSellStockIII {
    //Recursion
    // public int maxProfit(int[] prices) {
    //     return recursiveUtil( 0, 1, 2, prices );
    // }

    // public int recursiveUtil(int i, int canBuy, int capacity, int[] prices) {
    //     if( capacity == 0 ) return 0;
    //     if( i >= prices.length ) return 0;

    //     if( canBuy == 1 ) {
    //         int buy =  recursiveUtil( i+1, 0, capacity, prices ) - prices[i];
    //         int dontBuy = recursiveUtil( i+1, 1, capacity, prices );

    //         return Math.max( buy, dontBuy );
    //     } else {
    //         int sell =  recursiveUtil( i+1, 1, capacity-1, prices ) + prices[i];
    //         int dontSell = recursiveUtil( i+1, 0, capacity, prices );

    //         return Math.max( sell, dontSell );
    //     }
    // }

    //Memoisation
    // public int maxProfit(int[] prices) {
    //     int[][][] dp = new int[prices.length][2][3];

    //     for( int[][] canBuy: dp ) {
    //         for( int[] capacity: canBuy ) Arrays.fill( capacity, -1 );
    //     }

    //     return recursiveUtil( 0, 1, 2, prices, dp );
    // }

    // public int recursiveUtil(int i, int canBuy, int capacity, int[] prices, int[][][] dp) {
    //     if( capacity == 0 ) return 0;
    //     if( i >= prices.length ) return 0;

    //     if( dp[i][canBuy][capacity] != -1 ) return dp[i][canBuy][capacity];

    //     if( canBuy == 1 ) {
    //         int buy =  recursiveUtil( i+1, 0, capacity, prices, dp ) - prices[i];
    //         int dontBuy = recursiveUtil( i+1, 1, capacity, prices, dp );

    //         dp[i][canBuy][capacity] = Math.max( buy, dontBuy );
    //         return dp[i][canBuy][capacity];
    //     } else {
    //         int sell =  recursiveUtil( i+1, 1, capacity-1, prices, dp ) + prices[i];
    //         int dontSell = recursiveUtil( i+1, 0, capacity, prices, dp );

    //         dp[i][canBuy][capacity] = Math.max( sell, dontSell );
    //         return dp[i][canBuy][capacity];
    //     }
    // }

    //Tabulation
    // public int maxProfit(int[] prices) {
    //     int[][][] dp = new int[prices.length+1][2][3];

    //     for(int i=prices.length-1; i>=0; i--) {
    //         for(int canBuy=0; canBuy<=1; canBuy++) {
    //             for(int capacity=1; capacity<=2; capacity++) {
    //                 if( canBuy == 1 ) {
    //                     int buy =  dp[i+1][0][capacity] - prices[i];
    //                     int dontBuy = dp[i+1][1][capacity];

    //                     dp[i][canBuy][capacity] = Math.max( buy, dontBuy );
    //                 } else {
    //                     int sell =  dp[i+1][1][capacity-1] + prices[i];
    //                     int dontSell = dp[i+1][0][capacity];

    //                     dp[i][canBuy][capacity] = Math.max( sell, dontSell );
    //                 }
    //             }
    //         }
    //     }

    //     return dp[0][1][2];
    // }

    //Space-reduction
    public int maxProfit(int[] prices) {
        int[][] next = new int[2][3];
        int[][] curr = new int[2][3];

        for(int i=prices.length-1; i>=0; i--) {
            for(int canBuy=0; canBuy<=1; canBuy++) {
                for(int capacity=1; capacity<=2; capacity++) {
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

        return next[1][2];
    }
}
