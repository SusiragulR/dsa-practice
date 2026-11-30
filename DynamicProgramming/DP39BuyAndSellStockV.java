package DynamicProgramming;

public class DP39BuyAndSellStockV {
    private static final long NEG_INF = Long.MIN_VALUE / 4;

    // Let these transaction numbers denote the type of txn to be performed
    // 2 -> short sell txn
    // 1 -> normal txn
    // 0 -> bith can be done

    //Recursion
    // public long maximumProfit(int[] prices, int k) {
    //     return recursiveUtil( 0, 1, k, 0, prices );
    // }

    // public long recursiveUtil(int i, int canBuy, int capacity, int txn, int[] prices) {
    //     if( i >= prices.length ) return canBuy==1 ? 0L : NEG_INF;
    //     if( capacity == 0 ) return canBuy==1 ? 0L : NEG_INF;

    //     if( canBuy == 1 ) {
    //         long buyNormalTxn = recursiveUtil( i+1, 0, capacity, 1, prices ) - prices[i];
    //         long buyShortSellTxn = recursiveUtil( i+1, 0, capacity, 2, prices ) + prices[i];
    //         long dontBuy = recursiveUtil( i+1, 1, capacity, 0, prices );

    //         return Math.max( buyNormalTxn, Math.max( buyShortSellTxn, dontBuy ) );
    //     } else {
    //         long sellNormalTxn = NEG_INF;
    //         if( txn==1 || txn==0 ) sellNormalTxn = recursiveUtil( i+1, 1, capacity-1, 0, prices ) + prices[i];
    //         long sellShortSellTxn = NEG_INF;
    //         if( txn==2 || txn==0 ) sellShortSellTxn = recursiveUtil( i+1, 1, capacity-1, 0, prices ) - prices[i];
    //         long dontSell = recursiveUtil( i+1, 0, capacity, txn, prices );

    //         return Math.max( sellNormalTxn, Math.max( sellShortSellTxn, dontSell ) );
    //     }
    // }

    //Meoisation
    // public long maximumProfit(int[] prices, int k) {
    //     long[][][][] dp = new long[prices.length][2][k+1][3];

    //     for(long[][][] matd3: dp) for(long[][] mat: matd3) for(long[] arr: mat) Arrays.fill(arr, (long)-1);

    //     return recursiveUtil( 0, 1, k, 0, prices, dp );
    // }

    // public long recursiveUtil(int i, int canBuy, int capacity, int txn, int[] prices, long[][][][] dp) {
    //     if( i >= prices.length ) return canBuy==1 ? 0L : NEG_INF;
    //     if( capacity == 0 ) return canBuy==1 ? 0L : NEG_INF;

    //     if( dp[i][canBuy][capacity][txn] != (long)-1 ) return dp[i][canBuy][capacity][txn];

    //     if( canBuy == 1 ) {
    //         long buyNormalTxn = recursiveUtil( i+1, 0, capacity, 1, prices, dp ) - prices[i];
    //         long buyShortSellTxn = recursiveUtil( i+1, 0, capacity, 2, prices, dp ) + prices[i];
    //         long dontBuy = recursiveUtil( i+1, 1, capacity, 0, prices, dp );

    //         dp[i][canBuy][capacity][txn] = Math.max( buyNormalTxn, Math.max( buyShortSellTxn, dontBuy ) );
    //         return dp[i][canBuy][capacity][txn];
    //     } else {
    //         long sellNormalTxn = NEG_INF;
    //         if( txn==1 || txn==0 ) sellNormalTxn = recursiveUtil( i+1, 1, capacity-1, 0, prices, dp ) + prices[i];
    //         long sellShortSellTxn = NEG_INF;
    //         if( txn==2 || txn==0 ) sellShortSellTxn = recursiveUtil( i+1, 1, capacity-1, 0, prices, dp ) - prices[i];
    //         long dontSell = recursiveUtil( i+1, 0, capacity, txn, prices, dp );

    //         dp[i][canBuy][capacity][txn] = Math.max( sellNormalTxn, Math.max( sellShortSellTxn, dontSell ) );
    //         return dp[i][canBuy][capacity][txn];
    //     }
    // }

    //Tabulation
    // public long maximumProfit(int[] prices, int k) {
    //     int l = prices.length;
    //     long[][][][] dp = new long[l+1][2][k+1][3];

    //     // Base case 1: i == l (past last day) -> 0 if canBuy == 1, else NEG_INF
    //     for (int cap = 0; cap <= k; cap++) {
    //         for (int txn = 0; txn <= 2; txn++) {
    //             dp[l][1][cap][txn] = 0L;
    //             dp[l][0][cap][txn] = NEG_INF;
    //         }
    //     }

    //     // Base case 2: capacity == 0 -> 0 if canBuy == 1, else NEG_INF
    //     for (int ind = 0; ind <= l; ind++) {
    //         for (int txn = 0; txn <= 2; txn++) {
    //             dp[ind][1][0][txn] = 0L;
    //             dp[ind][0][0][txn] = NEG_INF;
    //         }
    //     }

    //     for(int i=l-1; i>=0; i--) {
    //         for(int canBuy=0; canBuy<=1; canBuy++) {
    //             for(int capacity=1; capacity<=k; capacity++) {
    //                 for(int txn=0; txn<=2; txn++) {
    //                     if( canBuy == 1 ) {
    //                         long buyNormalTxn = dp[i+1][0][capacity][1] - prices[i];
    //                         long buyShortSellTxn = dp[i+1][0][capacity][2] + prices[i];
    //                         long dontBuy = dp[i+1][1][capacity][0];

    //                         dp[i][canBuy][capacity][txn] = Math.max( buyNormalTxn, Math.max( buyShortSellTxn, dontBuy ) );
    //                     } else {
    //                         if(txn == 0) continue; //skip txn=0 when canBuy=0 (it's not possible)
    //                         long sellNormalTxn = NEG_INF;
    //                         if( txn==1 || txn==0 ) sellNormalTxn = dp[i+1][1][capacity-1][0] + prices[i];
    //                         long sellShortSellTxn = NEG_INF;
    //                         if( txn==2 || txn==0 ) sellShortSellTxn = dp[i+1][1][capacity-1][0] - prices[i];
    //                         long dontSell = dp[i+1][0][capacity][txn];

    //                         dp[i][canBuy][capacity][txn] = Math.max( sellNormalTxn, Math.max( sellShortSellTxn, dontSell ) );
    //                     }
    //                 }
    //             }
    //         }
    //     }

    //     return dp[0][1][k][0];
    // }

    //Space-reduction
    public long maximumProfit(int[] prices, int k) {
        int l = prices.length;
        long[][][] next = new long[2][k+1][3];
        long[][][] curr = new long[2][k+1][3];

        // Base case 1: i == l (past last day) -> 0 if canBuy == 1, else NEG_INF
        for (int cap = 0; cap <= k; cap++) {
            for (int txn = 0; txn <= 2; txn++) {
                next[1][cap][txn] = 0L;
                next[0][cap][txn] = NEG_INF;
            }
        }

        for(int i=l-1; i>=0; i--) {
            for(int canBuy=0; canBuy<=1; canBuy++) {
                for(int capacity=1; capacity<=k; capacity++) {
                    for(int txn=0; txn<=2; txn++) {
                        if( canBuy == 1 ) {
                            long buyNormalTxn = next[0][capacity][1] - prices[i];
                            long buyShortSellTxn = next[0][capacity][2] + prices[i];
                            long dontBuy = next[1][capacity][0];

                            curr[canBuy][capacity][txn] = Math.max( buyNormalTxn, Math.max( buyShortSellTxn, dontBuy ) );
                        } else {
                            if(txn == 0) continue; //skip txn=0 when canBuy=0 (it's not possible)
                            long sellNormalTxn = NEG_INF;
                            if( txn==1 || txn==0 ) sellNormalTxn = next[1][capacity-1][0] + prices[i];
                            long sellShortSellTxn = NEG_INF;
                            if( txn==2 || txn==0 ) sellShortSellTxn = next[1][capacity-1][0] - prices[i];
                            long dontSell = next[0][capacity][txn];

                            curr[canBuy][capacity][txn] = Math.max( sellNormalTxn, Math.max( sellShortSellTxn, dontSell ) );
                        }
                    }
                }
            }

            long[][][] temp = next;
            next = curr;
            curr = temp;
        }

        return next[1][k][0];
    }
}
