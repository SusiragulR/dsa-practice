package DynamicProgramming;

public class DP36BuyAndSellStockII {
    //Recursion
//     public int maxProfit(int[] prices) {
//         return recursiveUtil( 0, 1, prices );
//     }
//
//     public int recursiveUtil(int i, int canBuy, int[] prices) {
//         if( i >= prices.length ) return 0;
//
//         if( canBuy == 1 ) {
//             int buy =  recursiveUtil( i+1, 0, prices ) - prices[i];
//             int dontBuy = recursiveUtil( i+1, 1, prices );
//
//             return Math.max( buy, dontBuy );
//         } else {
//             int sell =  recursiveUtil( i+1, 1, prices ) + prices[i];
//             int dontSell = recursiveUtil( i+1, 0, prices );
//
//             return Math.max( sell, dontSell );
//         }
//     }

    //Memoisation
    // public int maxProfit(int[] prices) {
    //     int[][] dp = new int[prices.length][2];

    //     for( int[] arr: dp ) Arrays.fill( arr, -1 );

    //     return recursiveUtil( 0, 1, prices, dp );
    // }

    // public int recursiveUtil(int i, int canBuy, int[] prices, int[][] dp) {
    //     if( i >= prices.length ) return 0;

    //     if( dp[i][canBuy] != -1 ) return dp[i][canBuy];

    //     if( canBuy == 1 ) {
    //         int buy =  recursiveUtil( i+1, 0, prices, dp ) - prices[i];
    //         int dontBuy = recursiveUtil( i+1, 1, prices, dp );

    //         dp[i][canBuy] = Math.max( buy, dontBuy );
    //         return dp[i][canBuy];
    //     } else {
    //         int sell =  recursiveUtil( i+1, 1, prices, dp ) + prices[i];
    //         int dontSell = recursiveUtil( i+1, 0, prices, dp );

    //         dp[i][canBuy] = Math.max( sell, dontSell );
    //         return dp[i][canBuy];
    //     }
    // }

    //Tabulation
    // public int maxProfit(int[] prices) {
    //     int l = prices.length;
    //     int[][] dp = new int[prices.length+1][2];

    //     for(int i=l-1; i>=0; i--) {
    //         for(int canBuy=0; canBuy<=1; canBuy++) {
    //             if( canBuy == 1 ) {
    //                 int buy =  dp[i+1][0] - prices[i];
    //                 int dontBuy = dp[i+1][1];

    //                 dp[i][canBuy] = Math.max( buy, dontBuy );
    //             } else {
    //                 int sell =  dp[i+1][1] + prices[i];
    //                 int dontSell = dp[i+1][0];

    //                 dp[i][canBuy] = Math.max( sell, dontSell );
    //             }
    //         }
    //     }

    //     return dp[0][1];
    // }

    //Space-reduction
    public int maxProfit(int[] prices) {
        int l = prices.length;
        int[] prev = new int[2];
        int[] curr = new int[2];

        for(int i=l-1; i>=0; i--) {
            for(int canBuy=0; canBuy<=1; canBuy++) {
                if( canBuy == 1 ) {
                    int buy =  prev[0] - prices[i];
                    int dontBuy = prev[1];

                    curr[canBuy] = Math.max( buy, dontBuy );
                } else {
                    int sell =  prev[1] + prices[i];
                    int dontSell = prev[0];

                    curr[canBuy] = Math.max( sell, dontSell );
                }
            }

            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return prev[1];
    }

    //Saw another problem like this after solving this:
    // There will be a cooldown period of 1 day after selling the stock
    // means if we sell it today, we can't buy it tomorrow
    // so, we need to start the loop again from day after tomorrow
    // just a small tweak in the selling case block would solve this condition

    //// Previous:
    ////         else {
    ////             int sell =  recursiveUtil( i+1, 1, prices ) + prices[i];
    ////             int dontSell = recursiveUtil( i+1, 0, prices );
    ////
    ////             return Math.max( sell, dontSell );
    ////         }

    //// Modified:
    ////         else {
    ////             int sell =  recursiveUtil( i+2, 1, prices ) + prices[i];  ==> When we sell we start the loop from i+2
    ////             int dontSell = recursiveUtil( i+1, 0, prices );
    ////
    ////             return Math.max( sell, dontSell );
    ////         }
}
