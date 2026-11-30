package DynamicProgramming;

public class DP40BuyAndSellStockWithFee {
    public int maxProfit(int[] prices, int fee) {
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
                    int sell =  prev[1] + prices[i] - fee;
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
}
